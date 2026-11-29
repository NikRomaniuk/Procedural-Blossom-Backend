package io.github.nikromaniuk.proc_blossom.plant.dto;

import io.github.nikromaniuk.proc_blossom.common.util.Vector3;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

public record PlantCreateDto(
        @NotNull @Positive Long userId,
        @Valid Vector3 growthVector,
        @PositiveOrZero Double initialGrowthEnergy
) {

}

// --- JSON Example ---

/*
{
    "userId": 1,
    "growthVector":
    {
        "x": 0.0,
        "y": 1.0,
        "z": 0.2
    },
    "initialGrowthEnergy": 10.0
}
*/
