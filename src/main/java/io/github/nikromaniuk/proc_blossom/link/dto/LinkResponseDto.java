package io.github.nikromaniuk.proc_blossom.link.dto;

import io.github.nikromaniuk.proc_blossom.node.dto.NodeResponseDto;

public record LinkResponseDto(
        Long id,
        NodeResponseDto connectedFrom,
        NodeResponseDto connectedTo,
        Integer controlPointCount
) {

}
