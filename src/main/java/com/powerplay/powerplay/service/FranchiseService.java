package com.powerplay.powerplay.service;

import com.powerplay.powerplay.entity.Franchise;
import com.powerplay.powerplay.repository.FranchiseRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class FranchiseService {
    private final FranchiseRepository repository;

    public FranchiseService(FranchiseRepository repository) {
        this.repository = repository;
    }

    public List<Franchise> getAll() {
        return repository.findAll();
    }

    public Optional<Franchise> getById(UUID id) {
        return repository.findById(id);
    }

    public Franchise save(Franchise item) {
        return repository.save(item);
    }

    public void delete(UUID id) {
        repository.deleteById(id);
    }
}
