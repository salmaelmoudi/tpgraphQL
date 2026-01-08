package com.emsi.tpgraphql.mapper;

import com.emsi.tpgraphql.dtos.EtudiantDTO;
import com.emsi.tpgraphql.model.Centre;
import com.emsi.tpgraphql.model.Etudiant;
import com.emsi.tpgraphql.repositories.CentreRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class DtoToEtudiant {
    @Autowired
    CentreRepository centreRepository;
    public void toEtudiant(Etudiant et, EtudiantDTO dto) {
        Centre centre= centreRepository.findById(dto.centreId()).orElse(null);
        if (dto != null) {
            BeanUtils.copyProperties(dto,et);
            et.setCentre(centre);
        }
    }
}