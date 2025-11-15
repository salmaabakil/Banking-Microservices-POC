package org.example.beneficiaireservice.mapper;

import org.example.beneficiaireservice.DTO.BeneficiaireDTO;
import org.example.beneficiaireservice.entities.Beneficiaire;

public class BeneficiaireMapper {

    public static BeneficiaireDTO toDTO(Beneficiaire b) {
        return BeneficiaireDTO.builder()
                .id(b.getId())
                .nom(b.getNom())
                .prenom(b.getPrenom())
                .rib(b.getRib())
                .type(b.getType())
                .build();
    }

    public static Beneficiaire toEntity(BeneficiaireDTO dto) {
        return Beneficiaire.builder()
                .id(dto.getId())
                .nom(dto.getNom())
                .prenom(dto.getPrenom())
                .rib(dto.getRib())
                .type(dto.getType())
                .build();
    }
}

