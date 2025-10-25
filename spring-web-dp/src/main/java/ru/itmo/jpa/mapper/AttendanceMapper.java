package ru.itmo.jpa.mapper;

import ru.itmo.jpa.dto.AttendanceDto;
import ru.itmo.jpa.model.Attendance;

public class AttendanceMapper {

    public static AttendanceDto toDto(Attendance entity) {
        if (entity == null) return null;
        AttendanceDto dto = new AttendanceDto();
        dto.setId(entity.getId());
        dto.setStatus(entity.getStatus());
        dto.setRegisteredAt(entity.getRegisteredAt());
        dto.setCheckedAt(entity.getCheckedAt());
        dto.setClient(ClientMapper.toDtoSimple(entity.getClient()));
        dto.setSession(TrainingSessionMapper.toDtoSimple(entity.getSession()));
        return dto;
    }

    public static AttendanceDto toDtoSimple(Attendance entity) {
        if (entity == null) return null;
        AttendanceDto dto = new AttendanceDto();
        dto.setId(entity.getId());
        dto.setStatus(entity.getStatus());
        return dto;
    }
}
