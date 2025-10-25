package ru.itmo.jpa.dto;

import lombok.Data;
import ru.itmo.jpa.model.enums.Role;

@Data
public class RegisterRequest {
    private String username;
    private String password;
    private Role role;
}
