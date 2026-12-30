package com.powerplay.powerplay.service;

import com.powerplay.powerplay.entity.MatchMessage;
import com.powerplay.powerplay.repository.MatchMessageRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class MatchMessageService {
    private final MatchMessageRepository repository;

    public MatchMessageService(MatchMessageRepository repository) {
        this.repository = repository;
    }

    public List<MatchMessage> getAll() {
        return repository.findAll();
    }

    public Optional<MatchMessage> getById(UUID id) {
        return repository.findById(id);
    }

    public MatchMessage save(MatchMessage item) {
        return repository.save(item);
    }

    public void delete(UUID id) {
        repository.deleteById(id);
    }
}
