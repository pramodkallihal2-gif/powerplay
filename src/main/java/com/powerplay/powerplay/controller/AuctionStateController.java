package com.powerplay.powerplay.controller;

import com.powerplay.powerplay.entity.AuctionState;
import com.powerplay.powerplay.service.AuctionStateService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/auction-states")
@CrossOrigin(origins = "http://localhost:5500")
public class AuctionStateController {
    private final AuctionStateService service;

    public AuctionStateController(AuctionStateService service) {
        this.service = service;
    }

    @GetMapping
    public List<AuctionState> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<AuctionState> getById(@PathVariable UUID id) {
        return service.getById(id).map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<AuctionState> create(@RequestBody AuctionState item) {
        item.setId(null);
        return ResponseEntity.ok(service.save(item));
    }

    @PutMapping("/{id}")
    public ResponseEntity<AuctionState> update(@PathVariable UUID id, @RequestBody AuctionState item) {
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
