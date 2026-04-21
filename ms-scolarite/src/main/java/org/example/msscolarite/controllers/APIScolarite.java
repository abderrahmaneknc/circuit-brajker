package org.example.msscolarite.controllers;
import org.example.msscolarite.entities.Etudiant;
import org.example.msscolarite.model.Formation;
import org.example.msscolarite.proxy.FormationProxy;
import org.example.msscolarite.repositories.EtudiantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("api")
public class APIScolarite {
    @Autowired
    EtudiantRepository etudiantRep;
    @Autowired
    FormationProxy formationProxy;
    @GetMapping("etudiant/{id}")
    private Etudiant
    getEtudiantAvecFormation(@PathVariable("id")Long ide){
        Etudiant e = etudiantRep.findById(ide).get();
        Formation f =formationProxy.getFormation(e.getIdFormation());
        e.setFormation(f);
        return e;
    }
}
