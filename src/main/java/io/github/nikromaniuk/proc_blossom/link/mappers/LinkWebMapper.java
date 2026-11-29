package io.github.nikromaniuk.proc_blossom.link.mappers;

import io.github.nikromaniuk.proc_blossom.link.Link;
import io.github.nikromaniuk.proc_blossom.link.dto.LinkResponseDto;
import io.github.nikromaniuk.proc_blossom.node.domain.AbstractNode;
import io.github.nikromaniuk.proc_blossom.node.mappers.NodeWebMapper;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = NodeWebMapper.class)
public interface LinkWebMapper
{
    @Mapping(target = "id", ignore = true)
    @Mapping(source = "toNode", target = "connectedTo")
    @Mapping(source = "fromNode", target = "connectedFrom")
    @Mapping(source = "controlPointCount", target = "controlPointCount")
    Link toDomain(AbstractNode fromNode, AbstractNode toNode, Integer controlPointCount);

    LinkResponseDto toResponse(Link domain);
}
