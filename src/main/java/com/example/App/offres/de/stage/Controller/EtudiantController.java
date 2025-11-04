package com.example.App.offres.de.stage.Controller;


import com.example.App.offres.de.stage.Entity.Etudiant;
import com.example.App.offres.de.stage.Repositoriy.EtudiantRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/etudiants")
@RequiredArgsConstructor
public class EtudiantController {

    private final EtudiantRepository etudiantRepository;

    @GetMapping
    public List<Etudiant> getAllEtudiants() {
        return etudiantRepository.findAll();
    }

    @PostMapping
    public Etudiant createEtudiant(@RequestBody Etudiant etudiant) {
        return etudiantRepository.save(etudiant);
    }

    @GetMapping("/{id}")
    public Etudiant getEtudiantById(@PathVariable Long id) {
        return etudiantRepository.findById(id).orElse(null);
    }

    @PutMapping("/{id}")
    public Etudiant updateEtudiant(@PathVariable Long id, @RequestBody Etudiant updated) {
        Etudiant etudiant = etudiantRepository.findById(id).orElseThrow();
        etudiant.setNiveau(updated.getNiveau());
        etudiant.setSpeciality(updated.getSpeciality());
        etudiant.setCompetence(updated.getCompetence());
        etudiant.setCv(updated.getCv());
        return etudiantRepository.save(etudiant);
    }

    @DeleteMapping("/{id}")
    public void deleteEtudiant(@PathVariable Long id) {
        etudiantRepository.deleteById(id);
    }
}
