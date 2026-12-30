package com.powerplay.powerplay.controller;

import com.powerplay.powerplay.entity.MatchMessage;
import com.powerplay.powerplay.service.MatchMessageService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/match-messages")
@CrossOrigin(origins = "http://localhost:5500")
public class MatchMessageController {
    private final MatchMessageService service;

    public MatchMessageController(MatchMessageService service) {
        this.service = service;
    }

    @GetMapping
    public List<MatchMessage> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<MatchMessage> getById(@PathVariable UUID id) {
        return service.getById(id).map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<MatchMessage> create(@RequestBody MatchMessage item) {
        item.setId(null);
        return ResponseEntity.ok(service.save(item));
    }

    @PutMapping("/{id}")
    public ResponseEntity<MatchMessage> update(@PathVariable UUID id, @RequestBody MatchMessage item) {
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
