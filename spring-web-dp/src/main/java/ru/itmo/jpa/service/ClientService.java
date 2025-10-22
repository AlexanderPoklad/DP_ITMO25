package ru.itmo.jpa.service;

import org.springframework.stereotype.Service;
import ru.itmo.jpa.model.Client;
import ru.itmo.jpa.repository.ClientRepository;

import java.util.List;
import java.util.Optional;

@Service
public class ClientService {
    private final ClientRepository repo;

    public ClientService(ClientRepository repo) { this.repo = repo; }

    public List<Client> findAll() { return repo.findAll(); }
    public Optional<Client> findById(Long id) { return repo.findById(id); }
    public Client save(Client c) { return repo.save(c); }
    public void deleteById(Long id) { repo.deleteById(id); }
    public List<Client> findByLastName(String lastName) { return repo.findByLastNameContainingIgnoreCase(lastName); }
}

