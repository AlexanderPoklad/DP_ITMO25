package ru.itmo.jpa.dto;

import lombok.Data;
import ru.itmo.jpa.model.enums.Role;

@Data
public class UserDto {
    private Long id;
    private String username;
    private Role role;
    private boolean enabled;
}
