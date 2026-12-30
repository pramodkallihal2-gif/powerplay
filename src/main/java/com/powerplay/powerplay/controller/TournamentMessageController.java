package com.powerplay.powerplay.controller;

import com.powerplay.powerplay.entity.TournamentMessage;
import com.powerplay.powerplay.service.TournamentMessageService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/tournament-messages")
@CrossOrigin(origins = "http://localhost:5500")
public class TournamentMessageController {
    private final TournamentMessageService service;

    public TournamentMessageController(TournamentMessageService service) {
        this.service = service;
    }

    @GetMapping
    public List<TournamentMessage> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<TournamentMessage> getById(@PathVariable UUID id) {
        return service.getById(id).map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<TournamentMessage> create(@RequestBody TournamentMessage item) {
        item.setId(null);
        return ResponseEntity.ok(service.save(item));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TournamentMessage> update(@PathVariable UUID id, @RequestBody TournamentMessage item) {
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
