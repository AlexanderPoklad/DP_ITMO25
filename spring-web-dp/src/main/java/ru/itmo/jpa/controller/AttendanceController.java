package ru.itmo.jpa.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.itmo.jpa.model.Attendance;
import ru.itmo.jpa.service.AttendanceService;

import java.net.URI;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/attendance")
public class AttendanceController {

    private final ru.itmo.jpa.service.AttendanceService svc;

    public AttendanceController(AttendanceService svc) { this.svc = svc; }

    @GetMapping
    public List<ru.itmo.jpa.model.Attendance> all() { return svc.findAll(); }

    @GetMapping("/{id}")
    public ResponseEntity<ru.itmo.jpa.model.Attendance> get(@PathVariable Long id) {
        return svc.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<ru.itmo.jpa.model.Attendance> create(@RequestBody Attendance a) {
        a.setRegisteredAt(LocalDateTime.now());
        Attendance saved = svc.save(a);
        return ResponseEntity.created(URI.create("/api/attendance/" + saved.getId())).body(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Attendance> update(@PathVariable Long id, @RequestBody Attendance a) {
        return svc.findById(id).map(existing -> {
            a.setId(existing.getId());
            Attendance updated = svc.save(a);
            return ResponseEntity.ok(updated);
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        svc.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}

