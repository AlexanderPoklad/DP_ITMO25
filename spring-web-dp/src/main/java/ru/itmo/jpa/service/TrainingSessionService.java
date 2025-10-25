package ru.itmo.jpa.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.itmo.jpa.dto.TrainingSessionDto;
import ru.itmo.jpa.exception.ResourceNotFoundException;
import ru.itmo.jpa.mapper.TrainingSessionMapper;
import ru.itmo.jpa.model.TrainingSession;
import ru.itmo.jpa.repository.TrainingSessionRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class TrainingSessionService {

    private final TrainingSessionRepository sessionRepository;

    public List<TrainingSessionDto> getAll() {
        return sessionRepository.findAll().stream()
                .map(TrainingSessionMapper::toDto)
                .collect(Collectors.toList());
    }

    public TrainingSessionDto getById(Long id) {
        return sessionRepository.findById(id)
                .map(TrainingSessionMapper::toDto)
                .orElseThrow(() -> new ResourceNotFoundException("Тренировка не найдена"));
    }

    public TrainingSessionDto create(TrainingSession session) {
        return TrainingSessionMapper.toDto(sessionRepository.save(session));
    }

    public void delete(Long id) {
        if (!sessionRepository.existsById(id)) {
            throw new ResourceNotFoundException("Тренировка с id " + id + " не найдена");
        }
        sessionRepository.deleteById(id);
    }
}
