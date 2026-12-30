package com.powerplay.powerplay.controller;

import com.powerplay.powerplay.entity.MatchLineup;
import com.powerplay.powerplay.service.MatchLineupService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/match-lineups")
@CrossOrigin(origins = "http://localhost:5500")
public class MatchLineupController {
    private final MatchLineupService service;

    public MatchLineupController(MatchLineupService service) {
        this.service = service;
    }

    @GetMapping
    public List<MatchLineup> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<MatchLineup> getById(@PathVariable UUID id) {
        return service.getById(id).map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<MatchLineup> create(@RequestBody MatchLineup item) {
        item.setId(null);
        return ResponseEntity.ok(service.save(item));
    }

    @PutMapping("/{id}")
    public ResponseEntity<MatchLineup> update(@PathVariable UUID id, @RequestBody MatchLineup item) {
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
