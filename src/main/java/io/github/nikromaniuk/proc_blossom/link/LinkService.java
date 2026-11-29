package io.github.nikromaniuk.proc_blossom.link;

import io.github.nikromaniuk.proc_blossom.link.dto.LinkCreateDto;
import io.github.nikromaniuk.proc_blossom.link.dto.LinkResponseDto;
import io.github.nikromaniuk.proc_blossom.link.mappers.LinkPersistenceMapper;
import io.github.nikromaniuk.proc_blossom.link.mappers.LinkWebMapper;
import io.github.nikromaniuk.proc_blossom.node.domain.AbstractNode;
import io.github.nikromaniuk.proc_blossom.node.mappers.NodePersistenceMapper;
import io.github.nikromaniuk.proc_blossom.node.persistence.NodeEntity;
import io.github.nikromaniuk.proc_blossom.node.persistence.NodeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LinkService
{
    private final LinkRepository linkRepository;
    private final NodeRepository nodeRepository;
    private final LinkWebMapper linkWebMapper;
    private final LinkPersistenceMapper linkPersistenceMapper;
    private final NodePersistenceMapper nodePersistenceMapper;

    public LinkService(
            LinkRepository linkRepository,
            NodeRepository nodeRepository,
            LinkWebMapper linkWebMapper,
            LinkPersistenceMapper linkPersistenceMapper,
            NodePersistenceMapper nodePersistenceMapper)
    {
        this.linkRepository = linkRepository;
        this.nodeRepository = nodeRepository;
        this.linkWebMapper = linkWebMapper;
        this.linkPersistenceMapper = linkPersistenceMapper;
        this.nodePersistenceMapper = nodePersistenceMapper;
    }

    public List<LinkResponseDto> getAllLinks()
    {
        return linkRepository.findAll().stream()
                .map(linkPersistenceMapper::toDomain)
                .map(linkWebMapper::toResponse)
                .toList();
    }

    public void createLink(LinkCreateDto dto)
    {
        if (dto == null) { return; }

        if (dto.connectedFromId().equals(dto.connectedToId()))
        {
            throw new RuntimeException("A node cannot be connected to itself");
        }

        NodeEntity connectedFromEntity = getNodeEntityById(dto.connectedFromId());
        NodeEntity connectedToEntity = getNodeEntityById(dto.connectedToId());

        AbstractNode connectedFrom = nodePersistenceMapper.toDomain(connectedFromEntity);
        AbstractNode connectedTo = nodePersistenceMapper.toDomain(connectedToEntity);

        Link link = linkWebMapper.toDomain(connectedFrom, connectedTo, dto.controlPointCount());

        LinkEntity linkEntity = linkPersistenceMapper.toEntity(link, connectedToEntity, connectedFromEntity);

        linkRepository.save(linkEntity);
    }

    public Link getLinkById(Long id)
    {
        LinkEntity linkEntity = linkRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Requested Link not found"));

        return linkPersistenceMapper.toDomain(linkEntity);
    }

    private NodeEntity getNodeEntityById(Long id)
    {
        return nodeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Requested Node not found"));
    }
}
