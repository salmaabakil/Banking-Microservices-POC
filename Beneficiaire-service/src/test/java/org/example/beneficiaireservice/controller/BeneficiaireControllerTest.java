package org.example.beneficiaireservice.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.beneficiaireservice.DTO.BeneficiaireDTO;
import org.example.beneficiaireservice.entities.TypeBeneficiaire;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;


import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;


@SpringBootTest
@AutoConfigureMockMvc
public class BeneficiaireControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void createBeneficiaire_shouldReturnOk() throws Exception {
        BeneficiaireDTO dto = BeneficiaireDTO.builder()
                .nom("Test")
                .prenom("User")
                .rib("FR76 3000 6000 0112 3456 7890 189")
                .type(TypeBeneficiaire.PHYSIQUE)
                .build();


        mockMvc.perform(post("/api/beneficiaires")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isOk());
    }
}
