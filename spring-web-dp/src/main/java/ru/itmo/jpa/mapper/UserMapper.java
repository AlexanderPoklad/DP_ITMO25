package ru.itmo.jpa.mapper;

import ru.itmo.jpa.dto.UserDto;
import ru.itmo.jpa.model.User;

public class UserMapper {

    public static UserDto toDto(User entity) {
        if (entity == null) return null;
        UserDto dto = new UserDto();
        dto.setId(entity.getId());
        dto.setUsername(entity.getUsername());
        dto.setRole(entity.getRole());
        dto.setEnabled(entity.isEnabled());
        return dto;
    }
}
