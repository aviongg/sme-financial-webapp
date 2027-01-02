package com.app.sme_health_backend.testsupport;

import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.util.HashSet;
import java.util.Set;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.json.JsonMapper;
import tools.jackson.databind.node.ObjectNode;
import static org.junit.jupiter.api.Assertions.*;

/** Read-only acceptance inventory: preserves frozen V52 baseline + verifies explicit V53 delta. */
public final class V52CatalogAssertions {
    public static void verify(Connection connection) throws Exception {
        Path inventory = Path.of("../scripts/backup/manifests");
        var json = JsonMapper.builder().build();
        var expected = (ObjectNode) json.readTree(Files.readString(inventory.resolve("v52.json"))).get("catalog").deepCopy();
        var delta = json.readTree(Files.readString(inventory.resolve("v53_delta.json")));

        var expectedFunctions = (ObjectNode) expected.get("functions");
        delta.get("added_functions").properties().forEach(entry ->
                expectedFunctions.set(entry.getKey(), entry.getValue().deepCopy()));

        var expectedTables = (ObjectNode) expected.get("tables");
        delta.get("table_deltas").properties().forEach(entry -> {
            ObjectNode tableNode = (ObjectNode) expectedTables.get(entry.getKey());
            assertNotNull(tableNode, "V53 delta references missing V52 table: " + entry.getKey());
            JsonNode tableDelta = entry.getValue();
            tableNode.set("grants", tableDelta.get("grants").deepCopy());
            ObjectNode triggers = (ObjectNode) tableNode.get("triggers");
            tableDelta.get("added_triggers").properties().forEach(t ->
                    triggers.set(t.getKey(), t.getValue().deepCopy()));
        });

        try (var statement = connection.createStatement();
             var rows = statement.executeQuery(Files.readString(inventory.resolve("catalog.sql")))) {
            assertTrue(rows.next());
            var actual = json.readTree(rows.getString(1));
            for (String section : new String[]{"schema_owner", "schema_grants", "extensions", "tables", "sequences", "functions"}) {
                assertEquals(expected.get(section), actual.get(section), "V52+V53 catalog section: " + section);
            }
        }

        // Verify exact column-level UPDATE ACLs from V53 delta (narrowest row-locking compatibility only).
        for (var entry : delta.get("table_deltas").properties()) {
            String table = entry.getKey();
            JsonNode requiredUpdateCols = entry.getValue().get("required_update_columns");
            if (requiredUpdateCols == null) continue;
            for (var roleEntry : requiredUpdateCols.properties()) {
                String role = roleEntry.getKey();
                Set<String> expectedCols = new HashSet<>();
                roleEntry.getValue().forEach(c -> expectedCols.add(c.asText()));
                Set<String> actualCols = new HashSet<>();
                try (var ps = connection.prepareStatement(
                        "SELECT column_name FROM information_schema.column_privileges "
                                + "WHERE table_schema = 'public' AND table_name = ? "
                                + "AND grantee = ? AND privilege_type = 'UPDATE'")) {
                    ps.setString(1, table);
                    ps.setString(2, role);
                    try (var rs = ps.executeQuery()) {
                        while (rs.next()) {
                            actualCols.add(rs.getString(1));
                        }
                    }
                }
                assertEquals(expectedCols, actualCols,
                        "Column-level UPDATE ACL mismatch for " + role + " on " + table);
            }
        }
    }

    private V52CatalogAssertions() {}
}
