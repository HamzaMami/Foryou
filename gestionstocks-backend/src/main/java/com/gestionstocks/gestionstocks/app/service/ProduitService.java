package com.gestionstocks.gestionstocks.app.service;

import com.gestionstocks.gestionstocks.app.entity.Produit;
import com.gestionstocks.gestionstocks.app.repository.ProduitRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ProduitService {

    private final ProduitRepository produitRepository;

    public List<Produit> findAll() {
        return produitRepository.findAll();
    }

    public Optional<Produit> findById(Long id) {
        return produitRepository.findById(id);
    }

    public Produit save(Produit produit) {
        return produitRepository.save(produit);
    }

    public Produit update(Long id, Produit produit) {
        Produit existing = produitRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produit non trouvé"));
        existing.setNom(produit.getNom());
        existing.setCategorie(produit.getCategorie());
        existing.setPrix(produit.getPrix());
        existing.setFournisseur(produit.getFournisseur());
        existing.setSeuilMin(produit.getSeuilMin());
        return produitRepository.save(existing);
    }

    public void delete(Long id) {
        produitRepository.deleteById(id);
    }
}