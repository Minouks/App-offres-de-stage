package com.example.App.offres.de.stage.Entity;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.*;
import java.util.ArrayList;
import java.util.List;
@Entity
@Table(name = "etudiant")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
@ToString(callSuper = true)
public class Etudiant extends Utilisateur {

    private Integer niveau;
    private String speciality;
    private String competence;
    private String cv;

    @OneToMany(mappedBy = "etudiant", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnoreProperties({"etudiant"})
    @Builder.Default
    private List<Candidature> candidatures = new ArrayList<>();

    public void postuler(OffreDeStage offre, String message) {
        Candidature candidature = new Candidature(this, offre, message);
        candidatures.add(candidature);
    }
}