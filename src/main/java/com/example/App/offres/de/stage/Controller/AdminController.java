package com.example.App.offres.de.stage.Controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
public class AdminController {

    private final OffreDeStageRepository offreRepository;

    @GetMapping("/offres")
    public List<OffreDeStage> getAllOffres() {
        return offreRepository.findAll();
    }

    @PutMapping("/offres/{id}/valider")
    public OffreDeStage validerOffre(@PathVariable Long id) {
        OffreDeStage offre = offreRepository.findById(id).orElseThrow();
        offre.setStatut(StatutOffre.ACTIVE);
        return offreRepository.save(offre);
    }

    @PutMapping("/offres/{id}/rejeter")
    public OffreDeStage rejeterOffre(@PathVariable Long id) {
        OffreDeStage offre = offreRepository.findById(id).orElseThrow();
        offre.setStatut(StatutOffre.ARCHIVEE);
        return offreRepository.save(offre);
    }
}