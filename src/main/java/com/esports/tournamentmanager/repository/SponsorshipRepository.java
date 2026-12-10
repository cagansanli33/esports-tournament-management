package com.esports.tournamentmanager.repository;

import com.esports.tournamentmanager.model.entity.Sponsorship;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface SponsorshipRepository extends JpaRepository<Sponsorship, Long> {

    @Query("""
            select s from Sponsorship s
            join fetch s.sponsor
            join fetch s.tournament
            """)
    List<Sponsorship> findAllWithSponsorAndTournament();
}