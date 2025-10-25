package ru.itmo.jpa.mapper;

import ru.itmo.jpa.dto.TrainingSessionDto;
import ru.itmo.jpa.model.TrainingSession;
import java.util.stream.Collectors;

public class TrainingSessionMapper {

    public static TrainingSessionDto toDto(TrainingSession entity) {
        if (entity == null) return null;
        TrainingSessionDto dto = new TrainingSessionDto();
        dto.setId(entity.getId());
        dto.setTitle(entity.getTitle());
        dto.setDescription(entity.getDescription());
        dto.setStartDateTime(entity.getStartDateTime());
        dto.setDurationMinutes(entity.getDurationMinutes());
        dto.setCapacity(entity.getCapacity());
        dto.setStatus(entity.getStatus());
        dto.setInstructor(InstructorMapper.toDtoSimple(entity.getInstructor()));
        if (entity.getAttendees() != null)
            dto.setAttendees(entity.getAttendees().stream()
                    .map(AttendanceMapper::toDtoSimple)
                    .collect(Collectors.toList()));
        return dto;
    }

    public static TrainingSessionDto toDtoSimple(TrainingSession entity) {
        if (entity == null) return null;
        TrainingSessionDto dto = new TrainingSessionDto();
        dto.setId(entity.getId());
        dto.setTitle(entity.getTitle());
        dto.setStartDateTime(entity.getStartDateTime());
        return dto;
    }
}
