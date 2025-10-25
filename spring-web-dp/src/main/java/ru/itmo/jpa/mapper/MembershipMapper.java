package ru.itmo.jpa.mapper;

import ru.itmo.jpa.dto.MembershipDto;
import ru.itmo.jpa.model.Membership;

public class MembershipMapper {

    public static MembershipDto toDto(Membership entity) {
        if (entity == null) return null;
        MembershipDto dto = new MembershipDto();
        dto.setId(entity.getId());
        dto.setType(entity.getType());
        dto.setStartDate(entity.getStartDate());
        dto.setEndDate(entity.getEndDate());
        dto.setRemainingVisits(entity.getRemainingVisits());
        dto.setPrice(entity.getPrice());
        dto.setStatus(entity.getStatus());
        dto.setClient(ClientMapper.toDtoSimple(entity.getClient()));
        return dto;
    }

    public static MembershipDto toDtoSimple(Membership entity) {
        if (entity == null) return null;
        MembershipDto dto = new MembershipDto();
        dto.setId(entity.getId());
        dto.setType(entity.getType());
        dto.setStatus(entity.getStatus());
        return dto;
    }
}

