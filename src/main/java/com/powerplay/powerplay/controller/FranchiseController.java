package com.powerplay.powerplay.controller;

import com.powerplay.powerplay.entity.Franchise;
import com.powerplay.powerplay.service.FranchiseService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/franchises")
@CrossOrigin(origins = "http://localhost:5500")
public class FranchiseController {
    private final FranchiseService service;

    public FranchiseController(FranchiseService service) {
        this.service = service;
    }

    @GetMapping
    public List<Franchise> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Franchise> getById(@PathVariable UUID id) {
        return service.getById(id).map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Franchise> create(@RequestBody Franchise item) {
        item.setId(null);
        return ResponseEntity.ok(service.save(item));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Franchise> update(@PathVariable UUID id, @RequestBody Franchise item) {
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
