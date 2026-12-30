package com.powerplay.powerplay.service;

import com.powerplay.powerplay.entity.MatchLineup;
import com.powerplay.powerplay.repository.MatchLineupRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class MatchLineupService {
    private final MatchLineupRepository repository;

    public MatchLineupService(MatchLineupRepository repository) {
        this.repository = repository;
    }

    public List<MatchLineup> getAll() {
        return repository.findAll();
    }

    public Optional<MatchLineup> getById(UUID id) {
        return repository.findById(id);
    }

    public MatchLineup save(MatchLineup item) {
        return repository.save(item);
    }

    public void delete(UUID id) {
        repository.deleteById(id);
    }
}
