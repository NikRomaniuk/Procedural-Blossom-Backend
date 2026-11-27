package io.github.nikromaniuk.proc_blossom.node.mappers;


import io.github.nikromaniuk.proc_blossom.common.util.Position3;
import io.github.nikromaniuk.proc_blossom.common.util.Vector3;
import io.github.nikromaniuk.proc_blossom.node.NodeType;
import io.github.nikromaniuk.proc_blossom.node.domain.*;
import io.github.nikromaniuk.proc_blossom.node.persistence.NodeEntity;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ObjectFactory;

import java.util.Objects;

@Mapper(componentModel = "spring")
public interface NodePersistenceMapper
{
    AbstractNode toDomain(NodeEntity entity);

    @InheritInverseConfiguration(name = "toDomain")
    @Mapping(target = "type", expression = "java(resolveNodeType(domain))")
    NodeEntity toEntity(AbstractNode domain);

    // ==============
    // HELPER METHODS
    // ==============

    @ObjectFactory
    default AbstractNode createNode(NodeEntity entity)
    {
        if (entity == null) { return null; }

        Long id = entity.getId();
        NodeType type = entity.getType();
        Position3 position = entity.getPosition();
        Vector3 growthVector = entity.getGrowthVector();
        double radius = entity.getRadius();

        return switch (type)
        {
            case SEED       -> new SeedNode(id, position, growthVector, radius);
            case REGULAR    -> new RegularNode(id, position, growthVector, radius);
            case FLOWER     -> new FlowerNode(id, position, growthVector, radius);
            case FRUIT      -> new FruitNode(id, position, growthVector, radius);
        };
    }

    default NodeType resolveNodeType(AbstractNode domain)
    {
        if (domain == null) { return NodeType.SEED; }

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
