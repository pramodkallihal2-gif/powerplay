package com.powerplay.powerplay.service;

import com.powerplay.powerplay.entity.PlayerTrade;
import com.powerplay.powerplay.repository.PlayerTradeRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class PlayerTradeService {
    private final PlayerTradeRepository repository;

    public PlayerTradeService(PlayerTradeRepository repository) {
        this.repository = repository;
    }

    public List<PlayerTrade> getAll() {
        return repository.findAll();
    }

    public Optional<PlayerTrade> getById(UUID id) {
        return repository.findById(id);
    }

    public PlayerTrade save(PlayerTrade item) {
        return repository.save(item);
    }

    public void delete(UUID id) {
        repository.deleteById(id);
    }
}
