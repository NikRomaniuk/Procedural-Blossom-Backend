package io.github.nikromaniuk.proc_blossom.plant.mappers;

import io.github.nikromaniuk.proc_blossom.plant.Plant;
import io.github.nikromaniuk.proc_blossom.plant.dto.PlantCreateDto;
import io.github.nikromaniuk.proc_blossom.plant.dto.PlantResponseDto;
import io.github.nikromaniuk.proc_blossom.user.mappers.UserWebMapper;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = UserWebMapper.class)
public interface PlantWebMapper
{
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "user", ignore = true)
    Plant toDomain(PlantCreateDto createDto);

    PlantResponseDto toResponse(Plant domain);
}
