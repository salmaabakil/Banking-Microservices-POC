package org.example.virementservice.clients;

import org.example.beneficiaireservice.DTO.BeneficiaireDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "beneficiaire-service", url = "${clients.beneficiaire.url:http://localhost:8081}")
public interface BeneficiaireClient {

    @GetMapping("/api/beneficiaires/{id}")
    BeneficiaireDTO getById(@PathVariable("id") Long id);
}
