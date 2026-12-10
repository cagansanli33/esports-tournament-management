package com.esports.tournamentmanager.repository;

import com.esports.tournamentmanager.model.entity.Tournament;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface TournamentRepository extends JpaRepository<Tournament, Long> {

    @EntityGraph(attributePaths = {"registrations"})
    @Query("select t from Tournament t")
    List<Tournament> findAllWithRegistrations();

    @EntityGraph(attributePaths = {"registrations", "organizer"})
    @Query("select t from Tournament t where t.id = :id")
    Optional<Tournament> findByIdWithRegistrations(Long id);
}