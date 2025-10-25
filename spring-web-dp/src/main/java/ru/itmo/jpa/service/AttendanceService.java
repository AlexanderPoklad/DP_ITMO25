package ru.itmo.jpa.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.itmo.jpa.dto.AttendanceDto;
import ru.itmo.jpa.exception.ResourceNotFoundException;
import ru.itmo.jpa.mapper.AttendanceMapper;
import ru.itmo.jpa.model.Attendance;
import ru.itmo.jpa.repository.AttendanceRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class AttendanceService {

    private final AttendanceRepository attendanceRepository;

    public List<AttendanceDto> getAll() {
        return attendanceRepository.findAll().stream()
                .map(AttendanceMapper::toDto)
                .collect(Collectors.toList());
    }

    public AttendanceDto create(Attendance attendance) {
        Attendance saved = attendanceRepository.save(attendance);
        return AttendanceMapper.toDto(saved);
    }

    public List<AttendanceDto> getByClientId(Long clientId) {
        List<Attendance> attendances = attendanceRepository.findByClientId(clientId);
        if (attendances.isEmpty()) {
            throw new ResourceNotFoundException("Посещения для клиента с id " + clientId + " не найдены");
        }
        return attendances.stream()
                .map(AttendanceMapper::toDto)
                .collect(Collectors.toList());
    }
}
