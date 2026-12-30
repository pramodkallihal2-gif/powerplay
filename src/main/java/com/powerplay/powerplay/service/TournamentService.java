package com.powerplay.powerplay.service;

import com.powerplay.powerplay.entity.Tournament;
import com.powerplay.powerplay.repository.TournamentRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class TournamentService {
    private final TournamentRepository repository;

    public TournamentService(TournamentRepository repository) {
        this.repository = repository;
    }

    public List<Tournament> getAll() {
        return repository.findAll();
    }

    public Optional<Tournament> getById(UUID id) {
        return repository.findById(id);
    }

    public Tournament save(Tournament item) {
        return repository.save(item);
    }

    public void delete(UUID id) {
        repository.deleteById(id);
    }
}
