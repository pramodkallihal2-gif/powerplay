package com.powerplay.powerplay.controller;

import com.powerplay.powerplay.entity.TournamentTeam;
import com.powerplay.powerplay.service.TournamentTeamService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/tournament-teams")
@CrossOrigin(origins = "http://localhost:5500")
public class TournamentTeamController {
    private final TournamentTeamService service;

    public TournamentTeamController(TournamentTeamService service) {
        this.service = service;
    }

    @GetMapping
    public List<TournamentTeam> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<TournamentTeam> getById(@PathVariable UUID id) {
        return service.getById(id).map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<TournamentTeam> create(@RequestBody TournamentTeam item) {
        item.setId(null);
        return ResponseEntity.ok(service.save(item));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TournamentTeam> update(@PathVariable UUID id, @RequestBody TournamentTeam item) {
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
