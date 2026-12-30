package com.powerplay.powerplay.service;

import com.powerplay.powerplay.entity.TournamentInvitation;
import com.powerplay.powerplay.repository.TournamentInvitationRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class TournamentInvitationService {
    private final TournamentInvitationRepository repository;

    public TournamentInvitationService(TournamentInvitationRepository repository) {
        this.repository = repository;
    }

    public List<TournamentInvitation> getAll() {
        return repository.findAll();
    }

    public Optional<TournamentInvitation> getById(UUID id) {
        return repository.findById(id);
    }

    public TournamentInvitation save(TournamentInvitation item) {
        return repository.save(item);
    }

    public void delete(UUID id) {
        repository.deleteById(id);
    }
}
