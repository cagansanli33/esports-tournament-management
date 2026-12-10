package com.esports.tournamentmanager.repository;

import com.esports.tournamentmanager.model.entity.TeamManager;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TeamManagerRepository extends JpaRepository<TeamManager, Long> {
}