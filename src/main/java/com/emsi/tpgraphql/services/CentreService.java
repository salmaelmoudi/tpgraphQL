package com.emsi.tpgraphql.services;


import com.emsi.tpgraphql.model.Centre;
import com.emsi.tpgraphql.model.Etudiant;
import com.emsi.tpgraphql.repositories.CentreRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class CentreService {
    @Autowired
    CentreRepository centreRepository;

    public List<Centre> getCentres() {
        return centreRepository.findAll();
    }

    public Centre getCentre(Long id) {
        return centreRepository.findById(id).orElse(null);
    }
}