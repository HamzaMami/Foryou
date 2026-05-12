package com.gestionstocks.gestionstocks.app.service;

import com.gestionstocks.gestionstocks.app.entity.Alerte;
import com.gestionstocks.gestionstocks.app.repository.AlerteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AlerteService {

    private final AlerteRepository alerteRepository;

    public List<Alerte> findAll() {
        return alerteRepository.findAll();
    }

    public List<Alerte> findNonResolues() {
        return alerteRepository.findByResolue(false);
    }

    public Alerte resoudre(Long id) {
        Alerte alerte = alerteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Alerte non trouvée"));
        alerte.setResolue(true);
        return alerteRepository.save(alerte);
    }
}