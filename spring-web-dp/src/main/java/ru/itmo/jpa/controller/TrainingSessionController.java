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
import ru.itmo.jpa.model.TrainingSession;
import ru.itmo.jpa.service.TrainingService;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/sessions")
public class TrainingSessionController {

    private final TrainingService svc;

    public TrainingSessionController(TrainingService svc) { this.svc = svc; }

    @GetMapping
    public List<TrainingSession> all() { return svc.findAll(); }

    @GetMapping("/{id}")
    public ResponseEntity<TrainingSession> get(@PathVariable Long id) {
        return svc.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<TrainingSession> create(@RequestBody TrainingSession s) {
        TrainingSession saved = svc.save(s);
        return ResponseEntity.created(URI.create("/api/sessions/" + saved.getId())).body(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TrainingSession> update(@PathVariable Long id, @RequestBody TrainingSession s) {
        return svc.findById(id).map(existing -> {
            s.setId(existing.getId());
            TrainingSession updated = svc.save(s);
            return ResponseEntity.ok(updated);
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        svc.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
