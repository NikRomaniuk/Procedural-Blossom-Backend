package io.github.nikromaniuk.proc_blossom.user.mappers;


import io.github.nikromaniuk.proc_blossom.user.User;
import io.github.nikromaniuk.proc_blossom.user.UserEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserPersistenceMapper
{
    User toDomain(UserEntity entity);
    UserEntity toEntity(User domain);
}
