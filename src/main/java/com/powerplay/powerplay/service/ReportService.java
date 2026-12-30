package com.powerplay.powerplay.service;

import com.powerplay.powerplay.entity.Report;
import com.powerplay.powerplay.repository.ReportRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class ReportService {
    private final ReportRepository repository;

    public ReportService(ReportRepository repository) {
        this.repository = repository;
    }

    public List<Report> getAll() {
        return repository.findAll();
    }

    public Optional<Report> getById(UUID id) {
        return repository.findById(id);
    }

    public Report save(Report item) {
        return repository.save(item);
    }

    public void delete(UUID id) {
        repository.deleteById(id);
    }
}
