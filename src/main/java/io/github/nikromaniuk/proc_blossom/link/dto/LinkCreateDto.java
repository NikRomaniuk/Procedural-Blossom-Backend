package io.github.nikromaniuk.proc_blossom.link.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

public record LinkCreateDto(
        @NotNull @Positive Long connectedFromId,
        @NotNull @Positive Long connectedToId,
        @PositiveOrZero Integer controlPointCount
) {

}

// --- JSON Example ---

/*
{
    "connectedFromId": 1,
    "connectedToId": 2,
    "controlPointCount": 1
}
*/
