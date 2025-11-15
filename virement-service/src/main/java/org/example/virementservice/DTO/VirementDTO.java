package org.example.virementservice.DTO;

import jakarta.validation.constraints.*;
import lombok.*;
import org.example.virementservice.entitie.TypeVirement;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class VirementDTO {
    private Long id;

    @NotNull(message = "beneficiaireId obligatoire")
    private Long beneficiaireId;

    @NotBlank(message = "ribSource obligatoire")
    private String ribSource;

    @Positive(message = "montant doit être positif")
    private double montant;

    private String description;

    private LocalDateTime dateVirement;

    @NotNull(message = "type obligatoire")
    private TypeVirement type;
}
