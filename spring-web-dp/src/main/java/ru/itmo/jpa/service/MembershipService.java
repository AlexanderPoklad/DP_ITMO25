package ru.itmo.jpa.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.itmo.jpa.dto.MembershipDto;
import ru.itmo.jpa.exception.ResourceNotFoundException;
import ru.itmo.jpa.mapper.MembershipMapper;
import ru.itmo.jpa.model.Membership;
import ru.itmo.jpa.repository.MembershipRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class MembershipService {

    private final MembershipRepository membershipRepository;

    public List<MembershipDto> getAll() {
        return membershipRepository.findAll().stream()
                .map(MembershipMapper::toDto)
                .collect(Collectors.toList());
    }

    public MembershipDto getById(Long id) {
        return membershipRepository.findById(id)
                .map(MembershipMapper::toDto)
                .orElseThrow(() -> new ResourceNotFoundException("Абонемент не найден"));
    }

    public MembershipDto create(Membership membership) {
        return MembershipMapper.toDto(membershipRepository.save(membership));
    }

    public void delete(Long id) {
        if (!membershipRepository.existsById(id)) {
            throw new ResourceNotFoundException("Абонемент с id " + id + " не найден");
        }
        membershipRepository.deleteById(id);
    }
}
