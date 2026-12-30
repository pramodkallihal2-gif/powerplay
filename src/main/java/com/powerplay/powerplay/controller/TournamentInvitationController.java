package com.powerplay.powerplay.controller;

import com.powerplay.powerplay.entity.TournamentInvitation;
import com.powerplay.powerplay.service.TournamentInvitationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/tournament-invitations")
@CrossOrigin(origins = "http://localhost:5500")
public class TournamentInvitationController {
    private final TournamentInvitationService service;

    public TournamentInvitationController(TournamentInvitationService service) {
        this.service = service;
    }

    @GetMapping
    public List<TournamentInvitation> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<TournamentInvitation> getById(@PathVariable UUID id) {
        return service.getById(id).map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<TournamentInvitation> create(@RequestBody TournamentInvitation item) {
        item.setId(null);
        return ResponseEntity.ok(service.save(item));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TournamentInvitation> update(@PathVariable UUID id, @RequestBody TournamentInvitation item) {
        if (service.getById(id).isEmpty()) return ResponseEntity.notFound().build();
        item.setId(id);
        return ResponseEntity.ok(service.save(item));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        if (service.getById(id).isEmpty()) return ResponseEntity.notFound().build();
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
