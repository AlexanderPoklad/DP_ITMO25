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
import ru.itmo.jpa.model.Instructor;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/instructors")
public class InstructorController {

    private final ru.itmo.jpa.service.InstructorService svc;

    public InstructorController(ru.itmo.jpa.service.InstructorService svc) { this.svc = svc; }

    @GetMapping
    public List<ru.itmo.jpa.model.Instructor> all() { return svc.findAll(); }

    @GetMapping("/{id}")
    public ResponseEntity<ru.itmo.jpa.model.Instructor> get(@PathVariable Long id) {
        return svc.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<ru.itmo.jpa.model.Instructor> create(@RequestBody ru.itmo.jpa.model.Instructor i) {
        Instructor saved = svc.save(i);
        return ResponseEntity.created(URI.create("/api/instructors/" + saved.getId())).body(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ru.itmo.jpa.model.Instructor> update(@PathVariable Long id, @RequestBody ru.itmo.jpa.model.Instructor i) {
        return svc.findById(id).map(existing -> {
            i.setId(existing.getId());
            Instructor updated = svc.save(i);
            return ResponseEntity.ok(updated);
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        svc.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}

