package io.github.nikromaniuk.proc_blossom.plant.dto;

import io.github.nikromaniuk.proc_blossom.common.util.Vector3;
import io.github.nikromaniuk.proc_blossom.user.dto.UserResponseDto;

public record PlantResponseDto(
        Long id,
        Vector3 growthVector,
        Double initialGrowthEnergy,
        UserResponseDto user
) {

}
