package ru.itmo.jpa.mapper;

import ru.itmo.jpa.dto.ClientDto;
import ru.itmo.jpa.model.Client;
import java.util.stream.Collectors;

public class ClientMapper {

    public static ClientDto toDto(Client entity) {
        if (entity == null) return null;
        ClientDto dto = new ClientDto();
        dto.setId(entity.getId());
        dto.setFirstName(entity.getFirstName());
        dto.setLastName(entity.getLastName());
        dto.setBirthDate(entity.getBirthDate());
        dto.setPhone(entity.getPhone());
        dto.setEmail(entity.getEmail());
        dto.setNotes(entity.getNotes());
        if (entity.getMemberships() != null)
            dto.setMemberships(entity.getMemberships().stream()
                    .map(MembershipMapper::toDtoSimple)
                    .collect(Collectors.toList()));
        if (entity.getAttendances() != null)
            dto.setAttendances(entity.getAttendances().stream()
                    .map(AttendanceMapper::toDtoSimple)
                    .collect(Collectors.toList()));
        return dto;
    }

    public static ClientDto toDtoSimple(Client entity) {
        if (entity == null) return null;
        ClientDto dto = new ClientDto();
        dto.setId(entity.getId());
        dto.setFirstName(entity.getFirstName());
        dto.setLastName(entity.getLastName());
        dto.setPhone(entity.getPhone());
        return dto;
    }
}
