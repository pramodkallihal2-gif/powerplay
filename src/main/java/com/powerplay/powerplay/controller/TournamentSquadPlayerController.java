package com.powerplay.powerplay.controller;

import com.powerplay.powerplay.entity.TournamentSquadPlayer;
import com.powerplay.powerplay.service.TournamentSquadPlayerService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/tournament-squad-players")
@CrossOrigin(origins = "http://localhost:5500")
public class TournamentSquadPlayerController {
    private final TournamentSquadPlayerService service;

    public TournamentSquadPlayerController(TournamentSquadPlayerService service) {
        this.service = service;
    }

    @GetMapping
    public List<TournamentSquadPlayer> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<TournamentSquadPlayer> getById(@PathVariable UUID id) {
        return service.getById(id).map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<TournamentSquadPlayer> create(@RequestBody TournamentSquadPlayer item) {
        item.setId(null);
        return ResponseEntity.ok(service.save(item));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TournamentSquadPlayer> update(@PathVariable UUID id, @RequestBody TournamentSquadPlayer item) {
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
