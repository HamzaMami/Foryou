package com.gestionstocks.gestionstocks.app.repository;

import com.gestionstocks.gestionstocks.app.entity.Alerte;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface AlerteRepository extends JpaRepository<Alerte, Long> {

    List<Alerte> findByResolue(boolean resolue);
}