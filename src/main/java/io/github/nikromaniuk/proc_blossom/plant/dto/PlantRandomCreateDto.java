package io.github.nikromaniuk.proc_blossom.plant.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

public record PlantRandomCreateDto(
        @NotNull @Positive Long userId,
        @PositiveOrZero Integer amount,
        Long seed
) {

}

// --- JSON Example ---

/*
{
    "userId": 1,
    "amount": 5
}
*/
