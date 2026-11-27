package io.github.nikromaniuk.proc_blossom.link.mappers;

import io.github.nikromaniuk.proc_blossom.link.Link;
import io.github.nikromaniuk.proc_blossom.link.LinkEntity;
import io.github.nikromaniuk.proc_blossom.node.mappers.NodePersistenceMapper;
import io.github.nikromaniuk.proc_blossom.node.persistence.NodeEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = NodePersistenceMapper.class)
public interface LinkPersistenceMapper
{
    Link toDomain(LinkEntity entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(source = "connectedToEntity", target = "connectedTo")
    @Mapping(source = "connectedFromEntity", target = "connectedFrom")
    LinkEntity toEntity(Link domain,
                        NodeEntity connectedToEntity,
                        NodeEntity connectedFromEntity);
}
