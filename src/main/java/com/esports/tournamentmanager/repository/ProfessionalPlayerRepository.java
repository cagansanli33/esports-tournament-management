package com.esports.tournamentmanager.repository;

import com.esports.tournamentmanager.model.entity.ProfessionalPlayer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProfessionalPlayerRepository extends JpaRepository<ProfessionalPlayer, Long> {
}