package com.example.App.offres.de.stage.Repositoriy;

import com.example.App.offres.de.stage.Entity.Etudiant;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EtudiantRepository extends JpaRepository<Etudiant, Long> {
}
