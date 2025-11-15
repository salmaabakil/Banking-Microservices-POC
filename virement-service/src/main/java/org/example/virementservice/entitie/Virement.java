package org.example.virementservice.entitie;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;


@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class Virement {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long beneficiaireId;
    private String ribSource;
    private double montant;
    private String description;
    private LocalDateTime dateVirement;

    @Enumerated(EnumType.STRING)
    private TypeVirement type;
}
