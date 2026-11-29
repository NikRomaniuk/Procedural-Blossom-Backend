package io.github.nikromaniuk.proc_blossom.plant.mappers;

import io.github.nikromaniuk.proc_blossom.plant.Plant;
import io.github.nikromaniuk.proc_blossom.plant.PlantEntity;
import io.github.nikromaniuk.proc_blossom.user.mappers.UserPersistenceMapper;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

@Mapper(componentModel = "spring", uses = UserPersistenceMapper.class)
public interface PlantPersistenceMapper
{
    Plant toDomain(PlantEntity plantEntity);

    @Named("toEntity")
    PlantEntity toEntity(Plant plant);

    @Named("toNewEntity")
    @Mapping(target = "id", ignore = true)
    PlantEntity toNewEntity(Plant plant);
}
