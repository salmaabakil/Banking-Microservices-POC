package org.example.virementservice.service;

import lombok.RequiredArgsConstructor;
import org.example.virementservice.DTO.VirementDTO;
import org.example.virementservice.mapper.VirementMapper;
import org.example.virementservice.repository.VirementRepository;
import org.example.virementservice.entitie.Virement;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class VirementServiceImp implements VirementService {

    private final VirementRepository repo;

    @Override
    public List<VirementDTO> findAll() {
        return repo.findAll().stream().map(VirementMapper::toDTO).toList();
    }

    @Override
    public VirementDTO findById(Long id) {
        return repo.findById(id).map(VirementMapper::toDTO).orElse(null);
    }

    @Override
    public VirementDTO create(VirementDTO dto) {
        dto.setDateVirement(LocalDateTime.now());
        Virement saved = repo.save(VirementMapper.toEntity(dto));
        return VirementMapper.toDTO(saved);
    }

    @Override
    public VirementDTO update(Long id, VirementDTO dto) {
        return repo.findById(id).map(existing -> {
            existing.setBeneficiaireId(dto.getBeneficiaireId());
            existing.setRibSource(dto.getRibSource());
            existing.setMontant(dto.getMontant());
            existing.setDescription(dto.getDescription());
            existing.setType(dto.getType());
            return VirementMapper.toDTO(repo.save(existing));
        }).orElse(null);
    }

    @Override
    public void delete(Long id) {
        repo.deleteById(id);
    }
}
