package com.powerplay.powerplay.controller;

import com.powerplay.powerplay.entity.AuctionBid;
import com.powerplay.powerplay.service.AuctionBidService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/auction-bids")
@CrossOrigin(origins = "http://localhost:5500")
public class AuctionBidController {
    private final AuctionBidService service;

    public AuctionBidController(AuctionBidService service) {
        this.service = service;
    }

    @GetMapping
    public List<AuctionBid> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<AuctionBid> getById(@PathVariable UUID id) {
        return service.getById(id).map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<AuctionBid> create(@RequestBody AuctionBid item) {
        item.setId(null);
        return ResponseEntity.ok(service.save(item));
    }

    @PutMapping("/{id}")
    public ResponseEntity<AuctionBid> update(@PathVariable UUID id, @RequestBody AuctionBid item) {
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
