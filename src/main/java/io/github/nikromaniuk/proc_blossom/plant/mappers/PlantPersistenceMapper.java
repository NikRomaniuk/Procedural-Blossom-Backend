package io.github.nikromaniuk.proc_blossom.plant.mappers;

import io.github.nikromaniuk.proc_blossom.plant.Plant;
import io.github.nikromaniuk.proc_blossom.plant.PlantEntity;
import io.github.nikromaniuk.proc_blossom.user.mappers.UserPersistenceMapper;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = UserPersistenceMapper.class)
public interface PlantPersistenceMapper
{
    Plant toDomain(PlantEntity plantEntity);
    PlantEntity toEntity(Plant plant);

    @Mapping(target = "id", ignore = true)
    PlantEntity toNewEntity(Plant plant);
}
