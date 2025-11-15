package org.example.virementservice.mapper;

import org.example.virementservice.DTO.VirementDTO;
import org.example.virementservice.entitie.Virement;


public class VirementMapper {

    public static VirementDTO toDTO(Virement v) {
        if (v == null) return null;
        return VirementDTO.builder()
                .id(v.getId())
                .beneficiaireId(v.getBeneficiaireId())
                .ribSource(v.getRibSource())
                .montant(v.getMontant())
                .description(v.getDescription())
                .dateVirement(v.getDateVirement())
                .type(v.getType())
                .build();
    }

    public static Virement toEntity(VirementDTO dto) {
        if (dto == null) return null;
        return Virement.builder()
                .id(dto.getId())
                .beneficiaireId(dto.getBeneficiaireId())
                .ribSource(dto.getRibSource())
                .montant(dto.getMontant())
                .description(dto.getDescription())
                .dateVirement(dto.getDateVirement())
                .type(dto.getType())
                .build();
    }
}