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
import ru.itmo.jpa.model.Membership;
import ru.itmo.jpa.service.MembershipService;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/memberships")
public class MembershipController {

    private final MembershipService svc;

    public MembershipController(MembershipService svc) { this.svc = svc; }

    @GetMapping
    public List<Membership> all() { return svc.findAll(); }

    @GetMapping("/{id}")
    public ResponseEntity<Membership> get(@PathVariable Long id) {
        return svc.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Membership> create(@RequestBody Membership m) {
        Membership saved = svc.save(m);
        return ResponseEntity.created(URI.create("/api/memberships/" + saved.getId())).body(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Membership> update(@PathVariable Long id, @RequestBody Membership m) {
        return svc.findById(id).map(existing -> {
            m.setId(existing.getId());
            Membership updated = svc.save(m);
            return ResponseEntity.ok(updated);
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        svc.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
