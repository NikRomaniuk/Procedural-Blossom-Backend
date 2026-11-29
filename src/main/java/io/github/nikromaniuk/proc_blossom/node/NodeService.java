package io.github.nikromaniuk.proc_blossom.node;

import io.github.nikromaniuk.proc_blossom.node.domain.AbstractNode;
import io.github.nikromaniuk.proc_blossom.node.dto.NodeCreateDto;
import io.github.nikromaniuk.proc_blossom.node.dto.NodeResponseDto;
import io.github.nikromaniuk.proc_blossom.node.mappers.NodePersistenceMapper;
import io.github.nikromaniuk.proc_blossom.node.mappers.NodeWebMapper;
import io.github.nikromaniuk.proc_blossom.node.persistence.NodeEntity;
import io.github.nikromaniuk.proc_blossom.node.persistence.NodeRepository;
import io.github.nikromaniuk.proc_blossom.plant.Plant;
import io.github.nikromaniuk.proc_blossom.plant.PlantEntity;
import io.github.nikromaniuk.proc_blossom.plant.PlantRepository;
import io.github.nikromaniuk.proc_blossom.plant.mappers.PlantPersistenceMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class NodeService
{
    private final NodeRepository nodeRepository;
    private final NodeWebMapper nodeWebMapper;
    private final NodePersistenceMapper nodePersistenceMapper;
    private final PlantRepository plantRepository;
    private final PlantPersistenceMapper plantPersistenceMapper;

    public NodeService(
            NodeRepository nodeRepository,
            NodeWebMapper nodeWebMapper,
            NodePersistenceMapper nodePersistenceMapper,
            PlantRepository plantRepository,
            PlantPersistenceMapper plantPersistenceMapper
    ) {
        this.nodeRepository = nodeRepository;
        this.nodeWebMapper = nodeWebMapper;
        this.nodePersistenceMapper = nodePersistenceMapper;
        this.plantRepository = plantRepository;
        this.plantPersistenceMapper = plantPersistenceMapper;
    }

    public List<NodeResponseDto> getAllNodes()
    {
        return nodeRepository.findAll().stream()
                .map(nodePersistenceMapper::toDomain)
                .map(nodeWebMapper::toResponse)
                .toList();
    }

    @Transactional
    public NodeEntity createNode(NodeCreateDto createDto)
    {
        if (createDto == null)
        {
            throw new IllegalArgumentException("Create DTO must not be null");
        }

        PlantEntity plantEntity = plantRepository.findById(createDto.plantId())
                .orElseThrow(() -> new RuntimeException("Requested Plant not found"));
        Plant plant = plantPersistenceMapper.toDomain(plantEntity);

        AbstractNode node = nodeWebMapper.toDomain(createDto);
        node.setPlant(plant);

        NodeEntity nodeEntity = nodePersistenceMapper.toNewEntity(node);

        return nodeRepository.save(nodeEntity);
    }
}
