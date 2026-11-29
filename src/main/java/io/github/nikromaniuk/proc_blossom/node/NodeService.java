package io.github.nikromaniuk.proc_blossom.node;

import io.github.nikromaniuk.proc_blossom.node.domain.AbstractNode;
import io.github.nikromaniuk.proc_blossom.node.dto.NodeCreateDto;
import io.github.nikromaniuk.proc_blossom.node.dto.NodeResponseDto;
import io.github.nikromaniuk.proc_blossom.node.mappers.NodePersistenceMapper;
import io.github.nikromaniuk.proc_blossom.node.mappers.NodeWebMapper;
import io.github.nikromaniuk.proc_blossom.node.persistence.NodeEntity;
import io.github.nikromaniuk.proc_blossom.node.persistence.NodeRepository;
import io.github.nikromaniuk.proc_blossom.plant.Plant;
import io.github.nikromaniuk.proc_blossom.plant.PlantService;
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
    private final PlantService plantService;

    public NodeService(
            NodeRepository nodeRepository,
            NodeWebMapper nodeWebMapper,
            NodePersistenceMapper nodePersistenceMapper,
            PlantService plantService
    ) {
        this.nodeRepository = nodeRepository;
        this.nodeWebMapper = nodeWebMapper;
        this.nodePersistenceMapper = nodePersistenceMapper;
        this.plantService = plantService;
    }

    public List<NodeResponseDto> getAllNodes()
    {
        return nodeRepository.findAll().stream()
                .map(nodePersistenceMapper::toDomain)
                .map(nodeWebMapper::toResponse)
                .toList();
    }

    @Transactional
    public void createNode(NodeCreateDto createDto)
    {
        if (createDto == null)
        {
            throw new IllegalArgumentException("NodeCreateDto must not be null");
        }

        Plant plant = plantService.getPlantById(createDto.plantId());

        AbstractNode node = nodeWebMapper.toDomain(createDto);
        node.setPlant(plant);

        NodeEntity nodeEntity = nodePersistenceMapper.toNewEntity(node);

        nodeRepository.save(nodeEntity);
    }
}
