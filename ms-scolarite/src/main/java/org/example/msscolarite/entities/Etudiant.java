package org.example.msscolarite.entities;
import jakarta.persistence.*;
import lombok.*;
import java.util.Date;

import org.example.msscolarite.model.Formation;

@Entity
@Data
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class Etudiant {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idEtudiant;
    private String nom;
    @Temporal(TemporalType.DATE)
    private Date dateN;
    private String promo;
    @Temporal(TemporalType.DATE)
    private Date dateInsc;
    @ManyToOne
    private Etablissement etablissement;

    private Long idFormation;
    @Transient
    private Formation formation;
}
