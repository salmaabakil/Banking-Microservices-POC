package org.example.beneficiaireservice.service;

import lombok.RequiredArgsConstructor;
import org.example.beneficiaireservice.DTO.BeneficiaireDTO;
import org.example.beneficiaireservice.entities.Beneficiaire;
import org.example.beneficiaireservice.mapper.BeneficiaireMapper;
import org.example.beneficiaireservice.repository.BeneficiaireRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BeneficiaireServiceImp implements BeneficiaireService {

    private final BeneficiaireRepository repo;

    @Override
    public List<BeneficiaireDTO> findAll() {
        return repo.findAll()
                .stream()
                .map(BeneficiaireMapper::toDTO)
                .toList();
    }

    @Override
    public BeneficiaireDTO findById(Long id) {
        return repo.findById(id)
                .map(BeneficiaireMapper::toDTO)
                .orElse(null);
    }

    @Override
    public BeneficiaireDTO create(BeneficiaireDTO dto) {
        Beneficiaire entity = BeneficiaireMapper.toEntity(dto);
        return BeneficiaireMapper.toDTO(repo.save(entity));
    }

    @Override
    public BeneficiaireDTO update(Long id, BeneficiaireDTO dto) {
        return repo.findById(id)
                .map(existing -> {
                    existing.setNom(dto.getNom());
                    existing.setPrenom(dto.getPrenom());
                    existing.setRib(dto.getRib());
                    existing.setType(dto.getType());
                    return BeneficiaireMapper.toDTO(repo.save(existing));
                })
                .orElse(null);
    }

    @Override
    public void delete(Long id) {
        repo.deleteById(id);
    }
}
