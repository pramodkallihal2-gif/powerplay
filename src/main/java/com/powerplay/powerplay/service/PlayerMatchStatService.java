package com.powerplay.powerplay.service;

import com.powerplay.powerplay.entity.PlayerMatchStat;
import com.powerplay.powerplay.repository.PlayerMatchStatRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class PlayerMatchStatService {
    private final PlayerMatchStatRepository repository;

    public PlayerMatchStatService(PlayerMatchStatRepository repository) {
        this.repository = repository;
    }

    public List<PlayerMatchStat> getAll() {
        return repository.findAll();
    }

    public Optional<PlayerMatchStat> getById(UUID id) {
        return repository.findById(id);
    }

    public PlayerMatchStat save(PlayerMatchStat item) {
        return repository.save(item);
    }

    public void delete(UUID id) {
        repository.deleteById(id);
    }
}
