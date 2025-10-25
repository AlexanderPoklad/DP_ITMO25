package ru.itmo.jpa.mapper;

import ru.itmo.jpa.dto.InstructorDto;
import ru.itmo.jpa.model.Instructor;
import java.util.stream.Collectors;

public class InstructorMapper {

    public static InstructorDto toDto(Instructor entity) {
        if (entity == null) return null;
        InstructorDto dto = new InstructorDto();
        dto.setId(entity.getId());
        dto.setFirstName(entity.getFirstName());
        dto.setLastName(entity.getLastName());
        dto.setBirthDate(entity.getBirthDate());
        dto.setPhone(entity.getPhone());
        dto.setEmail(entity.getEmail());
        dto.setRole(entity.getRole());
        dto.setHireDate(entity.getHireDate());
        dto.setSalary(entity.getSalary());
        dto.setQualifications(entity.getQualifications());
        if (entity.getSessions() != null)
            dto.setSessions(entity.getSessions().stream()
                    .map(TrainingSessionMapper::toDtoSimple)
                    .collect(Collectors.toList()));
        return dto;
    }

    public static InstructorDto toDtoSimple(Instructor entity) {
        if (entity == null) return null;
        InstructorDto dto = new InstructorDto();
        dto.setId(entity.getId());
        dto.setFirstName(entity.getFirstName());
        dto.setLastName(entity.getLastName());
        return dto;
    }
}
