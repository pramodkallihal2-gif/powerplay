package com.powerplay.powerplay.controller;

import com.powerplay.powerplay.entity.PlayerTrade;
import com.powerplay.powerplay.service.PlayerTradeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/player-trades")
@CrossOrigin(origins = "http://localhost:5500")
public class PlayerTradeController {
    private final PlayerTradeService service;

    public PlayerTradeController(PlayerTradeService service) {
        this.service = service;
    }

    @GetMapping
    public List<PlayerTrade> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<PlayerTrade> getById(@PathVariable UUID id) {
        return service.getById(id).map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<PlayerTrade> create(@RequestBody PlayerTrade item) {
        item.setId(null);
        return ResponseEntity.ok(service.save(item));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PlayerTrade> update(@PathVariable UUID id, @RequestBody PlayerTrade item) {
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
