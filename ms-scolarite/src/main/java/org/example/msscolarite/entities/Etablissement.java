package org.example.msscolarite.entities;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;
import org.example.msscolarite.entities.Etudiant;

import java.util.Collection;

@Entity
@Data
@AllArgsConstructor
@Getter
@Setter
@NoArgsConstructor
public class Etablissement {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idEtablissement;
    private String nom;

    @OneToMany(mappedBy = "etablissement")
    @JsonIgnore
    private Collection<Etudiant> students;

}
