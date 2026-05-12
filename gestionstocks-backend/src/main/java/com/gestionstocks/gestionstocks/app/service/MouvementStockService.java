package com.gestionstocks.gestionstocks.app.service;

import com.gestionstocks.gestionstocks.app.entity.Alerte;
import com.gestionstocks.gestionstocks.app.entity.MouvementStock;
import com.gestionstocks.gestionstocks.app.entity.Stock;
import com.gestionstocks.gestionstocks.app.repository.AlerteRepository;
import com.gestionstocks.gestionstocks.app.repository.MouvementStockRepository;
import com.gestionstocks.gestionstocks.app.repository.StockRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MouvementStockService {

    private final MouvementStockRepository mouvementStockRepository;
    private final StockRepository stockRepository;
    private final AlerteRepository alerteRepository;

    public List<MouvementStock> findAll() {
        return mouvementStockRepository.findAll();
    }

    public List<MouvementStock> findByEntrepot(Long entrepotId) {
        return mouvementStockRepository.findByEntrepotId(entrepotId);
    }

    @Transactional
    public MouvementStock enregistrerMouvement(MouvementStock mouvement) {

        mouvement.setDate(LocalDate.now());

        // Bug fix: null-safe access to produit/entrepot IDs
        if (mouvement.getProduit() == null || mouvement.getProduit().getId() == null) {
            throw new RuntimeException("Produit invalide ou manquant");
        }
        if (mouvement.getEntrepot() == null || mouvement.getEntrepot().getId() == null) {
            throw new RuntimeException("Entrepôt invalide ou manquant");
        }

        Stock stock = stockRepository
                .findByProduitIdAndEntrepotId(
                        mouvement.getProduit().getId(),
                        mouvement.getEntrepot().getId())
                .orElseThrow(() -> new RuntimeException("Stock non trouvé pour ce produit/entrepôt"));

        if (mouvement.getType() == MouvementStock.TypeMouvement.ENTREE) {
            stock.setQuantite(stock.getQuantite() + mouvement.getQuantite());
        } else {
            if (stock.getQuantite() < mouvement.getQuantite()) {
                throw new RuntimeException("Stock insuffisant : disponible = "
                        + stock.getQuantite() + ", demandé = " + mouvement.getQuantite());
            }
            stock.setQuantite(stock.getQuantite() - mouvement.getQuantite());
        }

        stockRepository.save(stock);

        // Bug fix: only create an alert if no unresolved alert already exists for this stock
        if (stock.getQuantite() <= stock.getSeuilAlerte()) {
            boolean alerteExistante = alerteRepository
                    .findByResolue(false)
                    .stream()
                    .anyMatch(a -> a.getStock().getId().equals(stock.getId()));

            if (!alerteExistante) {
                Alerte alerte = new Alerte();
                alerte.setStock(stock);
                alerte.setMessage("Stock bas pour : "
                        + stock.getProduit().getNom()
                        + " (quantité : " + stock.getQuantite() + ")");
                alerte.setResolue(false);
                alerte.setDateCreation(LocalDate.now());
                alerteRepository.save(alerte);
            }
        }

        return mouvementStockRepository.save(mouvement);
    }
}
