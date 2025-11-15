package org.example.virementservice.repository;

import org.example.virementservice.entitie.Virement;
import org.springframework.data.jpa.repository.JpaRepository;


public interface VirementRepository extends JpaRepository<Virement, Long> {}
