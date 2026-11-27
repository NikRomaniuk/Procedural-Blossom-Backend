package io.github.nikromaniuk.proc_blossom.link.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record LinkCreateDto(
        @NotNull @Positive Long connectedFromId,
        @NotNull @Positive Long connectedToId)
{

}

// --- JSON Example ---

/*
{
  "connectedFromId": 1,
  "connectedToId": 2
}
*/
