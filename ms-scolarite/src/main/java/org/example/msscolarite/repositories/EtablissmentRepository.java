package org.example.msscolarite.repositories;

import feign.Param;
import org.example.msscolarite.entities.Etablissement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.data.rest.core.annotation.RestResource;

import java.util.List;

@RepositoryRestResource
public interface EtablissmentRepository
        extends JpaRepository<Etablissement, Long> {

}
