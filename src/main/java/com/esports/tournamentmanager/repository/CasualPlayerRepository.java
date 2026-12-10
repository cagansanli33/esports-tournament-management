package com.esports.tournamentmanager.repository;

import com.esports.tournamentmanager.model.entity.CasualPlayer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CasualPlayerRepository extends JpaRepository<CasualPlayer, Long> {
}