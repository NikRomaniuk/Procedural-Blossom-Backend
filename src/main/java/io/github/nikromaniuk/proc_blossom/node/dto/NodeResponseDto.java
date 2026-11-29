package io.github.nikromaniuk.proc_blossom.node.dto;

import io.github.nikromaniuk.proc_blossom.common.util.Position3;
import io.github.nikromaniuk.proc_blossom.common.util.Vector3;
import io.github.nikromaniuk.proc_blossom.node.NodeType;
import io.github.nikromaniuk.proc_blossom.plant.dto.PlantResponseDto;

public record NodeResponseDto(
        Long id,
        NodeType type,
        Position3 position,
        Vector3 growthVector,
        Double radius,
        PlantResponseDto plant
) {

}
