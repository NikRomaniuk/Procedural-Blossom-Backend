package io.github.nikromaniuk.proc_blossom.plant.dto;

public record PlantRandomResponseDto(
        long seed,
        int plantsCreated,
        int nodesCreated,
        int linksCreated
) {
    public String toSummaryMessage() {
        return ("Plant(s) created successfully:" +
                "\n\t- Plants Created: %d" +
                "\n\t- Nodes Created: %d" +
                "\n\t- Links Created: %d" +
                "\n\nFrom Seed: %d")
                .formatted(plantsCreated, nodesCreated, linksCreated, seed);
    }
}
