package com.esports.tournamentmanager.repository;

import com.esports.tournamentmanager.model.entity.Match;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface MatchRepository extends JpaRepository<Match, Long> {

    @Query("""
            select m from Match m
            join fetch m.tournament
            join fetch m.firstTeam
            join fetch m.secondTeam
            left join fetch m.venue
            """)
    List<Match> findAllWithDetails();

    @Query("""
        select count(m) > 0 from Match m
        where m.tournament.id = :tournamentId
        and (
            (m.firstTeam.id = :firstTeamId and m.secondTeam.id = :secondTeamId)
            or
            (m.firstTeam.id = :secondTeamId and m.secondTeam.id = :firstTeamId)
        )
        """)
    boolean existsMatchBetweenTeams(Long tournamentId, Long firstTeamId, Long secondTeamId);


}