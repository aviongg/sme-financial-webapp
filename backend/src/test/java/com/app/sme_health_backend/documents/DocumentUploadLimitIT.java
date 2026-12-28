package com.app.sme_health_backend.documents;

import com.app.sme_health_backend.documents.storage.DocumentFileValidator;
import com.app.sme_health_backend.testsupport.DisposablePostgres;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

import java.io.ByteArrayOutputStream;
import java.net.CookieManager;
import java.net.CookiePolicy;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Upload limits of the default profile over real HTTP. MockMvc bypasses the servlet container's multipart parsing, so
 * only a real request shows whether the container accepts what {@link DocumentFileValidator} allows.
 */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class DocumentUploadLimitIT extends DisposablePostgres {
    private static final String PASSWORD = "upload-limit-fixture-password-123";
    private static final int MAX_FILE_BYTES = (int) DocumentFileValidator.MAX_FILE_SIZE_BYTES;

    @Value("${local.server.port}") int port;
    private final ObjectMapper json = new ObjectMapper();
    private final HttpClient client = HttpClient.newBuilder()
            .cookieHandler(new CookieManager(null, CookiePolicy.ACCEPT_ALL)).build();

    @BeforeEach
    void signInWithBusiness() throws Exception {
        String email = "upload-limit-" + UUID.randomUUID() + "@example.test";
        assertEquals(201, post("/api/auth/register", Map.of("email", email, "password", PASSWORD, "fullName", "Upload Fixture")).statusCode());
        assertEquals(200, post("/api/auth/login", Map.of("email", email, "password", PASSWORD)).statusCode());
        assertEquals(201, post("/api/businesses", Map.of("businessName", "Upload Fixture", "businessType", "retail",
                "languagePreference", "en", "whatsappOptIn", false, "paymentBehavior", "2weeks",
                "ntnRegistered", true, "businessRegistered", true)).statusCode());
    }

    @Test
    void acceptsDocumentLargerThanTheContainerDefaultOfOneMegabyte() throws Exception {
        assertAccepted(2 * 1024 * 1024);
    }

    @Test
    void acceptsDocumentOfExactlyTheAdvertisedMaximum() throws Exception {
        assertAccepted(MAX_FILE_BYTES);
    }

    @Test
    void refusesDocumentOneByteOverTheMaximumAndStoresNothing() throws Exception {
        HttpResponse<String> response = upload(MAX_FILE_BYTES + 1);
        assertTrue(response.statusCode() >= 400, "Oversized upload returned " + response.statusCode());
        assertEquals(0, documents().size());
    }

    private void assertAccepted(int size) throws Exception {
        HttpResponse<String> response = upload(size);
        assertEquals(201, response.statusCode(), response.body());
        assertEquals(1, documents().size());
    }

    private JsonNode documents() throws Exception {
        HttpResponse<String> response = get("/api/documents");
        assertEquals(200, response.statusCode());
        return json.readTree(response.body());
    }

    private HttpResponse<String> upload(int size) throws Exception {
        byte[] pdf = new byte[size];
        byte[] signature = "%PDF-1.4\n".getBytes(StandardCharsets.US_ASCII);
        System.arraycopy(signature, 0, pdf, 0, signature.length);
        String boundary = "upload-limit-" + UUID.randomUUID();
        var body = new ByteArrayOutputStream(size + 512);
        body.writeBytes(("--" + boundary + "\r\nContent-Disposition: form-data; name=\"file\"; filename=\"statement.pdf\"\r\n"
                + "Content-Type: application/pdf\r\n\r\n").getBytes(StandardCharsets.UTF_8));
        body.writeBytes(pdf);
        body.writeBytes(("\r\n--" + boundary + "--\r\n").getBytes(StandardCharsets.UTF_8));
        return send(request("/api/documents/upload").header("Content-Type", "multipart/form-data; boundary=" + boundary)
                .POST(HttpRequest.BodyPublishers.ofByteArray(body.toByteArray())));
    }

    private HttpResponse<String> post(String path, Object body) throws Exception {
        return send(request(path).header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(json.writeValueAsString(body))));
    }

    private HttpRequest.Builder request(String path) throws Exception {
        JsonNode csrf = json.readTree(get("/api/auth/csrf").body());
        return HttpRequest.newBuilder(uri(path)).header(csrf.get("headerName").asText(), csrf.get("token").asText());
    }

    private HttpResponse<String> get(String path) throws Exception {
        return send(HttpRequest.newBuilder(uri(path)).GET());
    }

    private HttpResponse<String> send(HttpRequest.Builder request) throws Exception {
        return client.send(request.build(), HttpResponse.BodyHandlers.ofString());
    }

    private URI uri(String path) {
        return URI.create("http://localhost:" + port + path);
    }
}
