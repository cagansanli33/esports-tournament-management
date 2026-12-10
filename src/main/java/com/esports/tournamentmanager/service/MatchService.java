package com.esports.tournamentmanager.service;

import com.esports.tournamentmanager.model.entity.Match;
import com.esports.tournamentmanager.model.entity.Registration;
import com.esports.tournamentmanager.model.entity.Team;
import com.esports.tournamentmanager.model.entity.Tournament;
import com.esports.tournamentmanager.model.enums.MatchStatus;
import com.esports.tournamentmanager.repository.MatchRepository;
import com.esports.tournamentmanager.repository.RegistrationRepository;
import com.esports.tournamentmanager.repository.TournamentRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.esports.tournamentmanager.model.entity.Venue;
import com.esports.tournamentmanager.repository.VenueRepository;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MatchService {

    private final MatchRepository matchRepository;
    private final TournamentRepository tournamentRepository;
    private final RegistrationRepository registrationRepository;
    private final VenueRepository venueRepository;

    public List<Match> findAllMatches() {
        return matchRepository.findAllWithDetails();
    }

    @Transactional
    public Match generateMatchForTournament(Long tournamentId) {
        Tournament tournament = tournamentRepository.findById(tournamentId)
                .orElseThrow(() -> new IllegalArgumentException("Tournament not found."));

        List<Registration> checkedInRegistrations =
                registrationRepository.findCheckedInByTournamentId(tournamentId);

        if (checkedInRegistrations.size() < 2) {
            throw new IllegalStateException("Not enough checked-in teams to generate a match.");
        }

        Team firstTeam = checkedInRegistrations.get(0).getTeam();
        Team secondTeam = checkedInRegistrations.get(1).getTeam();

        boolean matchAlreadyExists = matchRepository.existsMatchBetweenTeams(
                tournamentId,
                firstTeam.getId(),
                secondTeam.getId()
        );

        if (matchAlreadyExists) {
            throw new IllegalStateException("A match between these teams already exists for this tournament.");
        }

        List<Venue> venues = venueRepository.findAll();

        boolean onlineMatch;
        Venue selectedVenue = null;

        if (venues.isEmpty()) {
            onlineMatch = true;
        } else {
            onlineMatch = false;
            selectedVenue = venues.get(0);
        }

        Match match = new Match(
                LocalDateTime.now().plusDays(1).withSecond(0).withNano(0),
                onlineMatch,
                tournament,
                firstTeam,
                secondTeam,
                selectedVenue
        );

        match.setStatus(MatchStatus.SCHEDULED);

        return matchRepository.save(match);
    }
}