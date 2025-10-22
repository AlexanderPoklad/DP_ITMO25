package ru.itmo.jpa.service;

import org.springframework.stereotype.Service;
import ru.itmo.jpa.model.Attendance;
import ru.itmo.jpa.repository.AttendanceRepository;

import java.util.List;
import java.util.Optional;

@Service
public class AttendanceService {
    private final AttendanceRepository repo;

    public AttendanceService(AttendanceRepository repo) { this.repo = repo; }

    public List<Attendance> findAll() { return repo.findAll(); }
    public Optional<Attendance> findById(Long id) { return repo.findById(id); }
    public Attendance save(Attendance a) { return repo.save(a); }
    public void deleteById(Long id) { repo.deleteById(id); }
    public List<Attendance> findByClient(Long clientId) { return repo.findByClient_Id(clientId); }
}

