package io.github.nikromaniuk.proc_blossom.node.mappers;

import io.github.nikromaniuk.proc_blossom.common.util.Position3;
import io.github.nikromaniuk.proc_blossom.common.util.Vector3;
import io.github.nikromaniuk.proc_blossom.node.NodeType;
import io.github.nikromaniuk.proc_blossom.node.domain.*;
import io.github.nikromaniuk.proc_blossom.node.dto.NodeCreateDto;
import io.github.nikromaniuk.proc_blossom.node.dto.NodeResponseDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ObjectFactory;

@Mapper(componentModel = "spring")
public interface NodeWebMapper
{
    @Mapping(target = "id", ignore = true)
    AbstractNode toDomain(NodeCreateDto createDto);

    @Mapping(target = "type", expression = "java(resolveNodeType(domain))")
    NodeResponseDto toResponse(AbstractNode domain);

    // ==============
    // HELPER METHODS
    // ==============

    @ObjectFactory
    default AbstractNode createNode(NodeCreateDto createDto)
    {
        if (createDto == null) { return null; }

        NodeType type = createDto.type();
        Position3 position = createDto.position();
        Vector3 growthVector = createDto.growthVector();
        double radius = createDto.radius();

        return switch (type)
        {
            case SEED       -> new SeedNode(null, position, growthVector, radius);
            case REGULAR    -> new RegularNode(null, position, growthVector, radius);
            case FLOWER     -> new FlowerNode(null, position, growthVector, radius);
            case FRUIT      -> new FruitNode(null, position, growthVector, radius);
        };
    }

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
