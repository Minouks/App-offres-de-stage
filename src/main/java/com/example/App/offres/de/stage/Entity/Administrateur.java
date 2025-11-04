package com.example.App.offres.de.stage.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.*;

@Entity
@Table(name = "administrateur")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@ToString(callSuper = true)
public class Administrateur extends Utilisateur {

    private String droitsAdmin;

    public void validerOffre(OffreDeStage offre) {
        offre.setStatut(StatutOffre.ACTIVE);
    }

    public void rejeterOffre(OffreDeStage offre) {
        offre.setStatut(StatutOffre.ARCHIVEE);
    }
}