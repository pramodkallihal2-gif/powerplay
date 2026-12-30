package com.powerplay.powerplay.service;

import com.powerplay.powerplay.entity.MatchDelivery;
import com.powerplay.powerplay.repository.MatchDeliveryRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class MatchDeliveryService {
    private final MatchDeliveryRepository repository;

    public MatchDeliveryService(MatchDeliveryRepository repository) {
        this.repository = repository;
    }

    public List<MatchDelivery> getAll() {
        return repository.findAll();
    }

    public Optional<MatchDelivery> getById(UUID id) {
        return repository.findById(id);
    }

    public MatchDelivery save(MatchDelivery item) {
        return repository.save(item);
    }

    public void delete(UUID id) {
        repository.deleteById(id);
    }
}
