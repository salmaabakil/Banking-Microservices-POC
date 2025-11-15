package org.example.beneficiaireservice.controller;

import lombok.RequiredArgsConstructor;
import org.example.beneficiaireservice.DTO.BeneficiaireDTO;
import org.example.beneficiaireservice.service.BeneficiaireService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/beneficiaires")
@RequiredArgsConstructor
public class BeneficiaireController {

    private final BeneficiaireService beneficiaireService;

    @GetMapping
    public ResponseEntity<List<BeneficiaireDTO>> findAll() {
        return ResponseEntity.ok(beneficiaireService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<BeneficiaireDTO> getOne(@PathVariable Long id) {
        BeneficiaireDTO dto = beneficiaireService.findById(id);
        return (dto != null) ? ResponseEntity.ok(dto) : ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<BeneficiaireDTO> create(@RequestBody BeneficiaireDTO dto) {
        BeneficiaireDTO created = beneficiaireService.create(dto);
        return ResponseEntity.ok(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<BeneficiaireDTO> update(
            @PathVariable Long id,
            @RequestBody BeneficiaireDTO dto
    ) {
        BeneficiaireDTO updated = beneficiaireService.update(id, dto);
        return (updated != null) ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        beneficiaireService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
