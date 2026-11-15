package io.github.nikromaniuk.proc_blossom.user;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class User
{
    private Long id;
    private String name;
    private String email;
    private String password;

    public User(Long id, String name, String email, String password)
    {
        this.id = id;
        this.name = name;
        this.email = email;
        this.password = password;
    }
}
