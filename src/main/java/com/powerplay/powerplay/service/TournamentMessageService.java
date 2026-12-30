package com.powerplay.powerplay.service;

import com.powerplay.powerplay.entity.TournamentMessage;
import com.powerplay.powerplay.repository.TournamentMessageRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class TournamentMessageService {
    private final TournamentMessageRepository repository;

    public TournamentMessageService(TournamentMessageRepository repository) {
        this.repository = repository;
    }

    public List<TournamentMessage> getAll() {
        return repository.findAll();
    }

    public Optional<TournamentMessage> getById(UUID id) {
        return repository.findById(id);
    }

    public TournamentMessage save(TournamentMessage item) {
        return repository.save(item);
    }

    public void delete(UUID id) {
        repository.deleteById(id);
    }
}
