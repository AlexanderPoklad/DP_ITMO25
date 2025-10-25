package ru.itmo.jpa.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.itmo.jpa.dto.InstructorDto;
import ru.itmo.jpa.exception.ResourceNotFoundException;
import ru.itmo.jpa.mapper.InstructorMapper;
import ru.itmo.jpa.model.Instructor;
import ru.itmo.jpa.repository.InstructorRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class InstructorService {

    private final InstructorRepository instructorRepository;

    public List<InstructorDto> getAll() {
        return instructorRepository.findAll().stream()
                .map(InstructorMapper::toDto)
                .collect(Collectors.toList());
    }

    public InstructorDto getById(Long id) {
        return instructorRepository.findById(id)
                .map(InstructorMapper::toDto)
                .orElseThrow(() -> new ResourceNotFoundException("Инструктор не найден"));
    }

    public InstructorDto create(Instructor instructor) {
        return InstructorMapper.toDto(instructorRepository.save(instructor));
    }

    public void delete(Long id) {
        if (!instructorRepository.existsById(id)) {
            throw new ResourceNotFoundException("Инструктор с id " + id + " не найден");
        }
        instructorRepository.deleteById(id);
    }
}
