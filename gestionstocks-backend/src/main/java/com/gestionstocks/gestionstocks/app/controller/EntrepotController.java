package com.gestionstocks.gestionstocks.app.controller;

import com.gestionstocks.gestionstocks.app.entity.Entrepot;
import com.gestionstocks.gestionstocks.app.service.EntrepotService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/entrepots")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4200")
public class EntrepotController {

    private final EntrepotService entrepotService;

    @GetMapping
    public List<Entrepot> getAll() {
        return entrepotService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Entrepot> getById(@PathVariable Long id) {
        return entrepotService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Entrepot> create(@Valid @RequestBody Entrepot entrepot) {
        return ResponseEntity.ok(entrepotService.save(entrepot));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Entrepot> update(@PathVariable Long id,
                                           @Valid @RequestBody Entrepot entrepot) {
        return ResponseEntity.ok(entrepotService.update(id, entrepot));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        entrepotService.delete(id);
        return ResponseEntity.noContent().build();
    }
}