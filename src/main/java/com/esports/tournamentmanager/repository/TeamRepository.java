package com.esports.tournamentmanager.repository;

import com.esports.tournamentmanager.model.entity.Team;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface TeamRepository extends JpaRepository<Team, Long> {

    @EntityGraph(attributePaths = {"playersByRosterNumber", "teamManager"})
    @Query("select t from Team t")
    List<Team> findAllWithPlayersAndManager();
}