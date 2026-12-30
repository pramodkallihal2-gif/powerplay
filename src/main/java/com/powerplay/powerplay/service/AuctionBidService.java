package com.powerplay.powerplay.service;

import com.powerplay.powerplay.entity.AuctionBid;
import com.powerplay.powerplay.repository.AuctionBidRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class AuctionBidService {
    private final AuctionBidRepository repository;

    public AuctionBidService(AuctionBidRepository repository) {
        this.repository = repository;
    }

    public List<AuctionBid> getAll() {
        return repository.findAll();
    }

    public Optional<AuctionBid> getById(UUID id) {
        return repository.findById(id);
    }

    public AuctionBid save(AuctionBid item) {
        return repository.save(item);
    }

    public void delete(UUID id) {
        repository.deleteById(id);
    }
}
