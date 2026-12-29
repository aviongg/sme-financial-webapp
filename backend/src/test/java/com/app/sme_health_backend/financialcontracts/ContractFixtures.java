package com.app.sme_health_backend.financialcontracts;

import tools.jackson.databind.JsonNode;
import tools.jackson.databind.json.JsonMapper;

import java.nio.file.Path;

/** Loads the worked examples in {@code contracts/fixtures}, which the frontend tests read too. */
public final class ContractFixtures {
    public static final JsonMapper JSON = JsonMapper.builder().build();
    private static final Path DIRECTORY = Path.of("..", "contracts", "fixtures");

    private ContractFixtures() {}

    public static JsonNode load(String name) {
        return JSON.readTree(DIRECTORY.resolve(name + ".json").toFile());
    }
}
