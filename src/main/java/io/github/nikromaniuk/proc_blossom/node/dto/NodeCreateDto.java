package io.github.nikromaniuk.proc_blossom.node.dto;

import io.github.nikromaniuk.proc_blossom.common.util.Position3;
import io.github.nikromaniuk.proc_blossom.common.util.Vector3;
import io.github.nikromaniuk.proc_blossom.node.NodeType;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

public record NodeCreateDto(
        @NotNull @Positive Long plantId,
        NodeType type,
        @Valid Position3 position,
        @Valid Vector3 growthVector,
        @PositiveOrZero Double radius
) {

}

// --- JSON Example ---

/*
{
    "plantId": 1,
    "type": "REGULAR",
    "position":
    {
        "x": 1.5,
        "y": 4.0,
        "z": -2.25
    },
    "growthVector":
    {
        "x": 0.0,
        "y": 1.0,
        "z": 0.2
    },
    "radius": 0.75
}
*/
