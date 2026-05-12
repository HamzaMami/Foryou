package com.gestionstocks.gestionstocks.app.service;

import com.gestionstocks.gestionstocks.app.entity.Entrepot;
import com.gestionstocks.gestionstocks.app.repository.EntrepotRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class EntrepotService {

    private final EntrepotRepository entrepotRepository;

    public List<Entrepot> findAll() {
        return entrepotRepository.findAll();
    }

    public Optional<Entrepot> findById(Long id) {
        return entrepotRepository.findById(id);
    }

    public Entrepot save(Entrepot entrepot) {
        return entrepotRepository.save(entrepot);
    }

    public Entrepot update(Long id, Entrepot entrepot) {
        Entrepot existing = entrepotRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Entrepot non trouvé"));
        existing.setNom(entrepot.getNom());
        existing.setAdresse(entrepot.getAdresse());
        existing.setCapacite(entrepot.getCapacite());
        return entrepotRepository.save(existing);
    }

    public void delete(Long id) {
        entrepotRepository.deleteById(id);
    }
}