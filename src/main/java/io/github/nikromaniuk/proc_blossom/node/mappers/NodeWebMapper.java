package io.github.nikromaniuk.proc_blossom.node.mappers;

import io.github.nikromaniuk.proc_blossom.node.NodeFactory;
import io.github.nikromaniuk.proc_blossom.node.NodeType;
import io.github.nikromaniuk.proc_blossom.node.domain.*;
import io.github.nikromaniuk.proc_blossom.node.dto.NodeCreateDto;
import io.github.nikromaniuk.proc_blossom.node.dto.NodeResponseDto;
import io.github.nikromaniuk.proc_blossom.plant.mappers.PlantWebMapper;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = { NodeFactory.class,
                                            PlantWebMapper.class})
public interface NodeWebMapper
{
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "plant", ignore = true)
    AbstractNode toDomain(NodeCreateDto createDto);

    @Mapping(target = "type", expression = "java(resolveNodeType(domain))")
    NodeResponseDto toResponse(AbstractNode domain);

    // ==============
    // HELPER METHODS
    // ==============

    default NodeType resolveNodeType(AbstractNode domain)
    {
        if (domain == null) { return null; }

        return switch (domain)
        {
            case RegularNode type   -> NodeType.REGULAR;
            case SeedNode type      -> NodeType.SEED;
            case FlowerNode type    -> NodeType.FLOWER;
            case FruitNode type     -> NodeType.FRUIT;
            default -> throw new IllegalArgumentException(  "Unsupported node class: " +
                                                            domain.getClass().getName());
        };
    }
}
