package com.aya.gestionabsences.entities;

import jakarta.persistence.*;
import lombok.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Classe {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nom;      // ex : "Petite section A"
    private String niveau;   // ex : "Petite / Moyenne / Grande section"

    @OneToMany(mappedBy = "classe")
    private List<Etudiant> etudiants = new ArrayList<>();
}