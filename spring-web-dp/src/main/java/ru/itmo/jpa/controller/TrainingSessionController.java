package ru.itmo.jpa.controller;

import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.itmo.jpa.dto.TrainingSessionDto;
import ru.itmo.jpa.model.TrainingSession;
import ru.itmo.jpa.service.TrainingSessionService;

import java.util.List;

@RestController
@RequestMapping("/api/sessions")
@RequiredArgsConstructor
public class TrainingSessionController {

    private final TrainingSessionService trainingSessionService;

    @Operation(summary = "все тренировки")
    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','INSTRUCTOR')")
    public List<TrainingSessionDto> getAll() {
        return trainingSessionService.getAll();
    }

    @Operation(summary = "тренировка по номеру id")
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','INSTRUCTOR')")
    public TrainingSessionDto getById(@PathVariable Long id) {
        return trainingSessionService.getById(id);
    }

    @Operation(summary = "Создать новую тренировку")
    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN','INSTRUCTOR')")
    public ResponseEntity<TrainingSessionDto> create(@RequestBody TrainingSession session) {
        return ResponseEntity.ok(trainingSessionService.create(session));
    }

    @Operation(summary = "Удалить тренировку по ID")
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','INSTRUCTOR')")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        trainingSessionService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
