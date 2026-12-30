package com.powerplay.powerplay.service;

import com.powerplay.powerplay.entity.Player;
import com.powerplay.powerplay.repository.PlayerRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class PlayerService {
    private final PlayerRepository repository;

    public PlayerService(PlayerRepository repository) {
        this.repository = repository;
    }

    public List<Player> getAll() {
        return repository.findAll();
    }

    public Optional<Player> getById(UUID id) {
        return repository.findById(id);
    }

    public Player save(Player item) {
        return repository.save(item);
    }

    public void delete(UUID id) {
        repository.deleteById(id);
    }
}
