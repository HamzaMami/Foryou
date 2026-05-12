package com.gestionstocks.gestionstocks.app.repository;

import com.gestionstocks.gestionstocks.app.entity.MouvementStock;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MouvementStockRepository extends JpaRepository<MouvementStock, Long> {

    List<MouvementStock> findByEntrepotId(Long entrepotId);
}