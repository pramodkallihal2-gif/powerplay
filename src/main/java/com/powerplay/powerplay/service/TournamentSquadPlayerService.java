package com.powerplay.powerplay.service;

import com.powerplay.powerplay.entity.TournamentSquadPlayer;
import com.powerplay.powerplay.repository.TournamentSquadPlayerRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class TournamentSquadPlayerService {
    private final TournamentSquadPlayerRepository repository;

    public TournamentSquadPlayerService(TournamentSquadPlayerRepository repository) {
        this.repository = repository;
    }

    public List<TournamentSquadPlayer> getAll() {
        return repository.findAll();
    }

    public Optional<TournamentSquadPlayer> getById(UUID id) {
        return repository.findById(id);
    }

    public TournamentSquadPlayer save(TournamentSquadPlayer item) {
        return repository.save(item);
    }

    public void delete(UUID id) {
        repository.deleteById(id);
    }
}
