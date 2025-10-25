package ru.itmo.jpa.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.itmo.jpa.dto.ClientDto;
import ru.itmo.jpa.exception.ResourceNotFoundException;
import ru.itmo.jpa.mapper.ClientMapper;
import ru.itmo.jpa.model.Client;
import ru.itmo.jpa.repository.ClientRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class ClientService {

    private final ClientRepository clientRepository;

    public List<ClientDto> getAll() {
        return clientRepository.findAll().stream()
                .map(ClientMapper::toDto)
                .collect(Collectors.toList());
    }

    public ClientDto getById(Long id) {
        return clientRepository.findById(id)
                .map(ClientMapper::toDto)
                .orElseThrow(() -> new ResourceNotFoundException("Клиент не найден"));
    }

    public ClientDto create(Client client) {
        return ClientMapper.toDto(clientRepository.save(client));
    }

    public void delete(Long id) {
        if (!clientRepository.existsById(id))
            throw new ResourceNotFoundException("Клиент не найден");
        clientRepository.deleteById(id);
    }
}
