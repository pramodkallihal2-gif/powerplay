package com.powerplay.powerplay.controller;

import com.powerplay.powerplay.entity.Match;
import com.powerplay.powerplay.service.MatchService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/matches")
@CrossOrigin(origins = "http://localhost:5500")
public class MatchController {
    private final MatchService service;

    public MatchController(MatchService service) {
        this.service = service;
    }

    @GetMapping
    public List<Match> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Match> getById(@PathVariable UUID id) {
        return service.getById(id).map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Match> create(@RequestBody Match item) {
        item.setId(null);
        return ResponseEntity.ok(service.save(item));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Match> update(@PathVariable UUID id, @RequestBody Match item) {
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
