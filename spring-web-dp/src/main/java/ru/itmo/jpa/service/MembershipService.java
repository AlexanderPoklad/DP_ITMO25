package ru.itmo.jpa.service;

import org.springframework.stereotype.Service;
import ru.itmo.jpa.model.Membership;
import ru.itmo.jpa.repository.MembershipRepository;

import java.util.List;
import java.util.Optional;

@Service
public class MembershipService {
    private final MembershipRepository repo;

    public MembershipService(MembershipRepository repo) { this.repo = repo; }

    public List<Membership> findAll() { return repo.findAll(); }
    public Optional<Membership> findById(Long id) { return repo.findById(id); }
    public Membership save(Membership m) { return repo.save(m); }
    public void deleteById(Long id) { repo.deleteById(id); }
}
