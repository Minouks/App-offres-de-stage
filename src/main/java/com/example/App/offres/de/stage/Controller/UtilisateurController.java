package com.example.App.offres.de.stage.Controller;
import com.example.App.offres.de.stage.Entity.Utilisateur;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/utilisateurs")
@RequiredArgsConstructor
public class UtilisateurController {

    private final UtilisateurRepository utilisateurRepository;

    /**
     * 🔹 Récupérer tous les utilisateurs (admin)
     */
    @GetMapping
    public List<Utilisateur> getAllUtilisateurs() {
        return utilisateurRepository.findAll();
    }

    /**
     * 🔹 Récupérer un utilisateur par ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<Utilisateur> getUtilisateurById(@PathVariable Long id) {
        Optional<Utilisateur> utilisateur = utilisateurRepository.findById(id);
        return utilisateur.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * 🔹 Créer un nouvel utilisateur
     * (pour tests ou insertion manuelle)
     */
    @PostMapping
    public ResponseEntity<Utilisateur> createUtilisateur(@RequestBody Utilisateur utilisateur) {
        Utilisateur saved = utilisateurRepository.save(utilisateur);
        return ResponseEntity.ok(saved);
    }

    /**
     * 🔹 Supprimer un utilisateur
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUtilisateur(@PathVariable Long id) {
        if (!utilisateurRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        utilisateurRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    /**
     * 🔹 Authentification simple (login)
     * ⚠️ Exemple basique — à sécuriser avec Spring Security + JWT
     */
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Utilisateur credentials) {
        Optional<Utilisateur> utilisateurOpt = utilisateurRepository.findByEmail(credentials.getEmail());

        if (utilisateurOpt.isPresent()) {
            Utilisateur utilisateur = utilisateurOpt.get();
            if (utilisateur.getMotDePasse().equals(credentials.getMotDePasse())) {
                return ResponseEntity.ok(utilisateur);
            } else {
                return ResponseEntity.status(401).body("Mot de passe incorrect !");
            }
        } else {
            return ResponseEntity.status(404).body("Utilisateur non trouvé !");
        }
    }
}
