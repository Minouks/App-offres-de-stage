package com.example.App.offres.de.stage.Repositoriy;

import com.example.App.offres.de.stage.Entity.Entreprise;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EntrepriseRepository extends JpaRepository<Entreprise, Long> {
}