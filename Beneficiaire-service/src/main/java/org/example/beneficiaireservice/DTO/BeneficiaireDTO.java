package org.example.beneficiaireservice.DTO;

import lombok.*;
import org.example.beneficiaireservice.entities.TypeBeneficiaire;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BeneficiaireDTO {
    private Long id;
    private String nom;
    private String prenom;
    private String rib;
    private TypeBeneficiaire type;
}

