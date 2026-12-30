package com.powerplay.powerplay.controller;

import com.powerplay.powerplay.entity.MatchDelivery;
import com.powerplay.powerplay.service.MatchDeliveryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/match-deliveries")
@CrossOrigin(origins = "http://localhost:5500")
public class MatchDeliveryController {
    private final MatchDeliveryService service;

    public MatchDeliveryController(MatchDeliveryService service) {
        this.service = service;
    }

    @GetMapping
    public List<MatchDelivery> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<MatchDelivery> getById(@PathVariable UUID id) {
        return service.getById(id).map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<MatchDelivery> create(@RequestBody MatchDelivery item) {
        item.setId(null);
        return ResponseEntity.ok(service.save(item));
    }

    @PutMapping("/{id}")
    public ResponseEntity<MatchDelivery> update(@PathVariable UUID id, @RequestBody MatchDelivery item) {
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
