package com.esports.tournamentmanager.repository;

import com.esports.tournamentmanager.model.entity.Sponsor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SponsorRepository extends JpaRepository<Sponsor, Long> {
}