package io.github.nikromaniuk.proc_blossom.node.mappers;

import io.github.nikromaniuk.proc_blossom.node.NodeFactory;
import io.github.nikromaniuk.proc_blossom.node.NodeType;
import io.github.nikromaniuk.proc_blossom.node.domain.*;
import io.github.nikromaniuk.proc_blossom.node.persistence.NodeEntity;
import io.github.nikromaniuk.proc_blossom.plant.mappers.PlantPersistenceMapper;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

@Mapper(componentModel = "spring", uses = { NodeFactory.class,
                                            PlantPersistenceMapper.class})
public interface NodePersistenceMapper
{
    AbstractNode toDomain(NodeEntity entity);

    @Named("toEntity")
    @Mapping(target = "plant", qualifiedByName = "toEntity")
    @Mapping(target = "type", expression = "java(resolveNodeType(domain))")
    NodeEntity toEntity(AbstractNode domain);

    @Named("toNewEntity")
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "plant", qualifiedByName = "toEntity")
    @Mapping(target = "type", expression = "java(resolveNodeType(domain))")
    NodeEntity toNewEntity(AbstractNode domain);

    // ==============
    // HELPER METHODS
    // ==============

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
