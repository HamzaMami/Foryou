package com.gestionstocks.gestionstocks.app.controller;

import com.gestionstocks.gestionstocks.app.entity.Alerte;
import com.gestionstocks.gestionstocks.app.service.AlerteService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/alertes")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4200")
public class AlerteController {

    private final AlerteService alerteService;

    @GetMapping
    public List<Alerte> getAll() {
        return alerteService.findAll();
    }

    @GetMapping("/non-resolues")
    public List<Alerte> getNonResolues() {
        return alerteService.findNonResolues();
    }

    @PutMapping("/{id}/resoudre")
    public ResponseEntity<Alerte> resoudre(@PathVariable Long id) {
        return ResponseEntity.ok(alerteService.resoudre(id));
    }
}