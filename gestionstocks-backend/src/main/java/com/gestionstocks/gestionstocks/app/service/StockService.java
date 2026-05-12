package com.gestionstocks.gestionstocks.app.service;

import com.gestionstocks.gestionstocks.app.entity.Stock;
import com.gestionstocks.gestionstocks.app.repository.StockRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class StockService {

    private final StockRepository stockRepository;

    public List<Stock> findAll() {
        return stockRepository.findAll();
    }

    public Optional<Stock> findById(Long id) {
        return stockRepository.findById(id);
    }

    public List<Stock> findByEntrepot(Long entrepotId) {
        return stockRepository.findByEntrepotId(entrepotId);
    }

    public List<Stock> findStocksBas() {
        // ← nom corrigé pour correspondre au repository
        return stockRepository.findStocksBas();
    }

    public Stock save(Stock stock) {
        return stockRepository.save(stock);
    }

    public Stock update(Long id, Stock stock) {
        Stock existing = stockRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Stock non trouvé"));
        existing.setQuantite(stock.getQuantite());
        existing.setSeuilAlerte(stock.getSeuilAlerte());
        existing.setProduit(stock.getProduit());
        existing.setEntrepot(stock.getEntrepot());
        return stockRepository.save(existing);
    }

    public void delete(Long id) {
        stockRepository.deleteById(id);
    }
}