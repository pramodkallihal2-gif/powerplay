package com.powerplay.powerplay.service;

import com.powerplay.powerplay.entity.AuctionState;
import com.powerplay.powerplay.repository.AuctionStateRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class AuctionStateService {
    private final AuctionStateRepository repository;

    public AuctionStateService(AuctionStateRepository repository) {
        this.repository = repository;
    }

    public List<AuctionState> getAll() {
        return repository.findAll();
    }

    public Optional<AuctionState> getById(UUID id) {
        return repository.findById(id);
    }

    public AuctionState save(AuctionState item) {
        return repository.save(item);
    }

    public void delete(UUID id) {
        repository.deleteById(id);
    }
}
