package io.github.nikromaniuk.proc_blossom.user.mappers;

import io.github.nikromaniuk.proc_blossom.user.User;
import io.github.nikromaniuk.proc_blossom.user.dto.UserCreateDto;
import io.github.nikromaniuk.proc_blossom.user.dto.UserResponseDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UserWebMapper
{
    @Mapping(target = "id", ignore = true)
    User toDomain(UserCreateDto createDto);

    UserResponseDto toResponse(User domain);
}
