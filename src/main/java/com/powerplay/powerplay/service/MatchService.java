package com.powerplay.powerplay.service;

import com.powerplay.powerplay.entity.Match;
import com.powerplay.powerplay.repository.MatchRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class MatchService {
    private final MatchRepository repository;

    public MatchService(MatchRepository repository) {
        this.repository = repository;
    }

    public List<Match> getAll() {
        return repository.findAll();
    }

    public Optional<Match> getById(UUID id) {
        return repository.findById(id);
    }

    public Match save(Match item) {
        return repository.save(item);
    }

    public void delete(UUID id) {
        repository.deleteById(id);
    }
}
