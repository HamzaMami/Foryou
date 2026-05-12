package com.gestionstocks.gestionstocks.app.controller;

import com.gestionstocks.gestionstocks.app.entity.Stock;
import com.gestionstocks.gestionstocks.app.service.StockService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/stocks")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4200")
public class StockController {

    private final StockService stockService;

    @GetMapping
    public List<Stock> getAll() {
        return stockService.findAll();
    }

    @GetMapping("/alertes")
    public List<Stock> getStocksBas() {
        return stockService.findStocksBas();
    }

    @GetMapping("/entrepot/{entrepotId}")
    public List<Stock> getByEntrepot(@PathVariable Long entrepotId) {
        return stockService.findByEntrepot(entrepotId);
    }

    @PostMapping
    public ResponseEntity<Stock> create(@Valid @RequestBody Stock stock) {
        return ResponseEntity.ok(stockService.save(stock));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Stock> update(@PathVariable Long id,
                                        @Valid @RequestBody Stock stock) {
        return ResponseEntity.ok(stockService.update(id, stock));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        stockService.delete(id);
        return ResponseEntity.noContent().build();
    }
}