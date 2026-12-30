package com.powerplay.powerplay.service;

import com.powerplay.powerplay.entity.TournamentTeam;
import com.powerplay.powerplay.repository.TournamentTeamRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class TournamentTeamService {
    private final TournamentTeamRepository repository;

    public TournamentTeamService(TournamentTeamRepository repository) {
        this.repository = repository;
    }

    public List<TournamentTeam> getAll() {
        return repository.findAll();
    }

    public Optional<TournamentTeam> getById(UUID id) {
        return repository.findById(id);
    }

    public TournamentTeam save(TournamentTeam item) {
        return repository.save(item);
    }

    public void delete(UUID id) {
        repository.deleteById(id);
    }
}
