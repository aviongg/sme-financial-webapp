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

        var expectedColUpdateGrants = json.createObjectNode();
        var expectedTables = (ObjectNode) expected.get("tables");
        delta.get("table_deltas").properties().forEach(entry -> {
            ObjectNode tableNode = (ObjectNode) expectedTables.get(entry.getKey());
            assertNotNull(tableNode, "V53 delta references missing V52 table: " + entry.getKey());
            JsonNode tableDelta = entry.getValue();
            tableNode.set("grants", tableDelta.get("grants").deepCopy());
            ObjectNode triggers = (ObjectNode) tableNode.get("triggers");
            tableDelta.get("added_triggers").properties().forEach(t ->
                    triggers.set(t.getKey(), t.getValue().deepCopy()));
            JsonNode requiredCols = tableDelta.get("required_update_columns");
            if (requiredCols != null) {
                ObjectNode tableColNode = json.createObjectNode();
                ObjectNode colAcls = json.createObjectNode();
                for (String role : new String[]{"finsight_app", "finsight_backup", "PUBLIC"}) {
                    var arr = json.createArrayNode();
                    JsonNode roleNode = requiredCols.get(role);
                    if (roleNode != null) {
                        java.util.List<String> sorted = new java.util.ArrayList<>();
                        roleNode.forEach(c -> sorted.add(c.asText()));
                        java.util.Collections.sort(sorted);
                        sorted.forEach(col -> {
                            arr.add(col);
                            var aclArr = (tools.jackson.databind.node.ArrayNode) colAcls.get(col);
                            if (aclArr == null) {
                                aclArr = json.createArrayNode();
                                colAcls.set(col, aclArr);
                            }
                            aclArr.add(role + ":UPDATE");
                        });
                    }
                    tableColNode.set(role, arr);
                }
                tableColNode.set("column_acls", colAcls);
                expectedColUpdateGrants.set(entry.getKey(), tableColNode);
            }
        });
        expected.set("column_update_grants", expectedColUpdateGrants);
        expected.set("unexpected_table_grants", json.createObjectNode());

        try (var statement = connection.createStatement();
             var rows = statement.executeQuery(Files.readString(inventory.resolve("catalog.sql")))) {
            assertTrue(rows.next());
            var actual = json.readTree(rows.getString(1));
            for (String section : new String[]{
                    "schema_owner", "schema_grants", "extensions", "tables",
                    "sequences", "functions", "column_update_grants", "unexpected_table_grants"}) {
                assertEquals(expected.get(section), actual.get(section), "V52+V53 catalog section: " + section);
            }
        }

        // Verify exact effective column-level UPDATE ACLs across direct, inherited, and PUBLIC grants.
        for (var entry : delta.get("table_deltas").properties()) {
            String table = entry.getKey();
            JsonNode requiredUpdateCols = entry.getValue().get("required_update_columns");
            if (requiredUpdateCols == null) continue;
            for (String role : new String[]{"finsight_app", "finsight_backup", "public"}) {
                Set<String> expectedCols = new HashSet<>();
                JsonNode roleNode = requiredUpdateCols.get(role.equals("public") ? "PUBLIC" : role);
                if (roleNode != null) roleNode.forEach(c -> expectedCols.add(c.asText()));
                Set<String> actualCols = new HashSet<>();
                try (var ps = connection.prepareStatement(
                        "SELECT a.attname FROM pg_attribute a "
                                + "JOIN pg_class c ON c.oid = a.attrelid "
                                + "JOIN pg_namespace n ON n.oid = c.relnamespace "
                                + "WHERE n.nspname = 'public' AND c.relname = ? "
                                + "AND a.attnum > 0 AND NOT a.attisdropped "
                                + "AND has_column_privilege(?, c.oid, a.attname, 'UPDATE')")) {
                    ps.setString(1, table);
                    ps.setString(2, role);
                    try (var rs = ps.executeQuery()) {
                        while (rs.next()) {
                            actualCols.add(rs.getString(1));
                        }
                    }
                }
                assertEquals(expectedCols, actualCols,
                        "Effective column-level UPDATE ACL mismatch for " + role + " on " + table);
            }
        }
    }

    private V52CatalogAssertions() {}
}
