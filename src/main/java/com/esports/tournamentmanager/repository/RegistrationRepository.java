package com.esports.tournamentmanager.repository;

import com.esports.tournamentmanager.model.entity.Registration;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface RegistrationRepository extends JpaRepository<Registration, Long> {

    boolean existsByTeamIdAndTournamentId(Long teamId, Long tournamentId);

    @Query("""
            select r from Registration r
            join fetch r.team
            join fetch r.tournament
            left join fetch r.payment
            """)
    List<Registration> findAllWithDetails();

    @Query("""
        select r from Registration r
        join fetch r.team
        where r.tournament.id = :tournamentId
        and r.status = com.esports.tournamentmanager.model.enums.RegistrationStatus.CHECKED_IN
        """)
    List<Registration> findCheckedInByTournamentId(Long tournamentId);


}