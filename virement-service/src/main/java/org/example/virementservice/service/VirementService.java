package org.example.virementservice.service;

import org.example.virementservice.DTO.VirementDTO;
import java.util.List;

public interface VirementService {
    List<VirementDTO> findAll();
    VirementDTO findById(Long id);
    VirementDTO create(VirementDTO dto);
    VirementDTO update(Long id, VirementDTO dto);
    void delete(Long id);
}
