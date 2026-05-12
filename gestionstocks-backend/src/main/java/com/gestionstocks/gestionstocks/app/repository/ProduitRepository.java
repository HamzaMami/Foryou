package com.gestionstocks.gestionstocks.app.repository;

import com.gestionstocks.gestionstocks.app.entity.Produit;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProduitRepository extends JpaRepository<Produit, Long> {
}