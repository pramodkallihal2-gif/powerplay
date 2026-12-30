package com.powerplay.powerplay.controller;

import com.powerplay.powerplay.entity.PlayerMatchStat;
import com.powerplay.powerplay.service.PlayerMatchStatService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/player-match-stats")
@CrossOrigin(origins = "http://localhost:5500")
public class PlayerMatchStatController {
    private final PlayerMatchStatService service;

    public PlayerMatchStatController(PlayerMatchStatService service) {
        this.service = service;
    }

    @GetMapping
    public List<PlayerMatchStat> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<PlayerMatchStat> getById(@PathVariable UUID id) {
        return service.getById(id).map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<PlayerMatchStat> create(@RequestBody PlayerMatchStat item) {
        item.setId(null);
        return ResponseEntity.ok(service.save(item));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PlayerMatchStat> update(@PathVariable UUID id, @RequestBody PlayerMatchStat item) {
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
