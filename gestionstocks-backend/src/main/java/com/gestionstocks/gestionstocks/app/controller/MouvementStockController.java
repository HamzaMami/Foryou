package com.gestionstocks.gestionstocks.app.controller;

import com.gestionstocks.gestionstocks.app.entity.MouvementStock;
import com.gestionstocks.gestionstocks.app.service.MouvementStockService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/mouvements")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4200")
public class MouvementStockController {

    private final MouvementStockService mouvementStockService;

    @GetMapping
    public List<MouvementStock> getAll() {
        return mouvementStockService.findAll();
    }

    @GetMapping("/entrepot/{entrepotId}")
    public List<MouvementStock> getByEntrepot(@PathVariable Long entrepotId) {
        return mouvementStockService.findByEntrepot(entrepotId);
    }

    @PostMapping
    public ResponseEntity<MouvementStock> create(@Valid @RequestBody MouvementStock mouvement) {
        return ResponseEntity.ok(mouvementStockService.enregistrerMouvement(mouvement));
    }
}