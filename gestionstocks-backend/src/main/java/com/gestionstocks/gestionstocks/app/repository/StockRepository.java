package com.gestionstocks.gestionstocks.app.repository;

import com.gestionstocks.gestionstocks.app.entity.Stock;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;
import java.util.Optional;

public interface StockRepository extends JpaRepository<Stock, Long> {

    List<Stock> findByEntrepotId(Long entrepotId);

    Optional<Stock> findByProduitIdAndEntrepotId(Long produitId, Long entrepotId);

    // ← @Query car on compare deux champs de la même entité
    @Query("SELECT s FROM Stock s WHERE s.quantite <= s.seuilAlerte")
    List<Stock> findStocksBas();
}