package com.emsi.tpgraphql.repositories;

import com.emsi.tpgraphql.model.Etudiant;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EtudiantRepository extends JpaRepository<Etudiant, Long> {
}