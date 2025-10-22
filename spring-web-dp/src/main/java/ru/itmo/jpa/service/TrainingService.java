package ru.itmo.jpa.service;

import org.springframework.stereotype.Service;
import ru.itmo.jpa.model.TrainingSession;
import ru.itmo.jpa.repository.TrainingSessionRepository;

import java.util.List;
import java.util.Optional;

@Service
public class TrainingService {
    private final TrainingSessionRepository repo;

    public TrainingService(TrainingSessionRepository repo) { this.repo = repo; }

    public List<TrainingSession> findAll() { return repo.findAll(); }
    public Optional<TrainingSession> findById(Long id) { return repo.findById(id); }
    public TrainingSession save(TrainingSession s) { return repo.save(s); }
    public void deleteById(Long id) { repo.deleteById(id); }
}

