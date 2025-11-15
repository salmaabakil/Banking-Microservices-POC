package org.example.beneficiaireservice.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class Beneficiaire {
    @Id
    @GeneratedValue
    private Long id;

    private String nom;
    private String prenom;
    private String rib;

    @Enumerated(EnumType.STRING)
    private TypeBeneficiaire type;
}
