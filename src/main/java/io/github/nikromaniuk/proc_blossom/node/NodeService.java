package io.github.nikromaniuk.proc_blossom.node;

import io.github.nikromaniuk.proc_blossom.node.domain.AbstractNode;
import io.github.nikromaniuk.proc_blossom.node.dto.NodeCreateDto;
import io.github.nikromaniuk.proc_blossom.node.dto.NodeResponseDto;
import io.github.nikromaniuk.proc_blossom.node.mappers.NodePersistenceMapper;
import io.github.nikromaniuk.proc_blossom.node.mappers.NodeWebMapper;
import io.github.nikromaniuk.proc_blossom.node.persistence.NodeEntity;
import io.github.nikromaniuk.proc_blossom.node.persistence.NodeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NodeService
{
    private final NodeRepository nodeRepository;
    private final NodeWebMapper nodeWebMapper;
    private final NodePersistenceMapper nodePersistenceMapper;

    public NodeService(
            NodeRepository nodeRepository,
            NodeWebMapper nodeWebMapper,
            NodePersistenceMapper nodePersistenceMapper
    ) {
        this.nodeRepository = nodeRepository;
        this.nodeWebMapper = nodeWebMapper;
        this.nodePersistenceMapper = nodePersistenceMapper;
    }

    public List<NodeResponseDto> getAllNodes()
    {
        List<NodeEntity> nodeEntities = nodeRepository.findAll();

        return nodeRepository.findAll().stream()
                .map(nodePersistenceMapper::toDomain)
                .map(nodeWebMapper::toResponse)
                .toList();
    }

    public void createNode(NodeCreateDto createDto)
    {
        if (createDto == null) { return; }

        AbstractNode node = nodeWebMapper.toDomain(createDto);

        NodeEntity nodeEntity = nodePersistenceMapper.toEntity(node);

        nodeRepository.save(nodeEntity);
    }
}
