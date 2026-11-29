package io.github.nikromaniuk.proc_blossom.user;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class UserEntity
{
    private Long id;

    private String name;
    private String email;
    private String password;
}
