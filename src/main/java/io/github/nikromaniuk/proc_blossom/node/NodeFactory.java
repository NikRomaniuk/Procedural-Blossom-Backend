package io.github.nikromaniuk.proc_blossom.node;

import io.github.nikromaniuk.proc_blossom.common.util.Position3;
import io.github.nikromaniuk.proc_blossom.common.util.Vector3;
import io.github.nikromaniuk.proc_blossom.node.domain.*;
import io.github.nikromaniuk.proc_blossom.node.dto.NodeCreateDto;
import io.github.nikromaniuk.proc_blossom.node.persistence.NodeEntity;
import io.github.nikromaniuk.proc_blossom.plant.Plant;
import io.github.nikromaniuk.proc_blossom.plant.mappers.PlantPersistenceMapper;
import org.mapstruct.ObjectFactory;
import org.springframework.stereotype.Component;

@Component
public class NodeFactory
{
    private final PlantPersistenceMapper plantPersistenceMapper;

    public NodeFactory(PlantPersistenceMapper plantPersistenceMapper)
    {
        this.plantPersistenceMapper = plantPersistenceMapper;
    }

    @ObjectFactory
    public AbstractNode createNode(NodeEntity nodeEntity)
    {
        if (nodeEntity == null)
        {
            throw new IllegalArgumentException("NodeEntity must not be null");
        }

        Long id = nodeEntity.getId();
        NodeType type = nodeEntity.getType();
        Position3 position = nodeEntity.getPosition();
        Vector3 growthVector = nodeEntity.getGrowthVector();
        double radius = nodeEntity.getRadius();
        Plant plant = plantPersistenceMapper.toDomain(nodeEntity.getPlant());

        return switch (type)
        {
            case SEED       -> new SeedNode     (id, position, growthVector, radius, plant);
            case REGULAR    -> new RegularNode  (id, position, growthVector, radius, plant);
            case FLOWER     -> new FlowerNode   (id, position, growthVector, radius, plant);
            case FRUIT      -> new FruitNode    (id, position, growthVector, radius, plant);
        };
    }

    @ObjectFactory
    public AbstractNode createNode(NodeCreateDto createDto)
    {
        if (createDto == null)
        {
            throw new IllegalArgumentException("NodeCreateDto must not be null");
        }

        NodeType type = createDto.type();
        Position3 position = createDto.position();
        Vector3 growthVector = createDto.growthVector();
        double radius = createDto.radius();

        return switch (type)
        {
            case SEED       -> new SeedNode     (null, position, growthVector, radius, null);
            case REGULAR    -> new RegularNode  (null, position, growthVector, radius, null);
            case FLOWER     -> new FlowerNode   (null, position, growthVector, radius, null);
            case FRUIT      -> new FruitNode    (null, position, growthVector, radius, null);
        };
    }
}
