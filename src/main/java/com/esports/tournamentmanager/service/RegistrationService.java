package com.esports.tournamentmanager.service;

import com.esports.tournamentmanager.model.entity.Payment;
import com.esports.tournamentmanager.model.entity.Registration;
import com.esports.tournamentmanager.model.entity.Team;
import com.esports.tournamentmanager.model.entity.Tournament;
import com.esports.tournamentmanager.model.enums.PaymentMethod;
import com.esports.tournamentmanager.repository.RegistrationRepository;
import com.esports.tournamentmanager.repository.TeamRepository;
import com.esports.tournamentmanager.repository.TournamentRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class RegistrationService {

    private final RegistrationRepository registrationRepository;
    private final TeamRepository teamRepository;
    private final TournamentRepository tournamentRepository;

    public List<Registration> findAllRegistrations() {
        return registrationRepository.findAllWithDetails();
    }

    @Transactional
    public Registration registerTeamForTournament(Long teamId,
                                                  Long tournamentId,
                                                  PaymentMethod paymentMethod) {

        Team team = teamRepository.findById(teamId)
                .orElseThrow(() -> new IllegalArgumentException("Team not found."));

        Tournament tournament = tournamentRepository.findById(tournamentId)
                .orElseThrow(() -> new IllegalArgumentException("Tournament not found."));

        validateTournamentOpen(tournament);
        validateTeamEligibility(team);
        validateDuplicateRegistration(team, tournament);
        validateTournamentCapacity(tournament);

        LocalDate registrationDate = LocalDate.now();
        LocalDate paymentDeadline = tournament.getRegistrationDeadline();

        Registration registration = new Registration(
                registrationDate,
                paymentDeadline,
                team,
                tournament
        );

        Payment payment = new Payment(
                tournament.getRegistrationFee(),
                paymentMethod,
                registration
        );

        registration.assignPayment(payment);

        tournament.addRegistration(registration);

        return registrationRepository.save(registration);
    }

    public void validateTournamentOpen(Tournament tournament) {
        if (tournament == null) {
            throw new IllegalArgumentException("Tournament cannot be null.");
        }

        if (LocalDate.now().isAfter(tournament.getRegistrationDeadline())) {
            throw new IllegalStateException("Registration for this tournament is closed.");
        }
    }

    public void validateTeamEligibility(Team team) {
        if (team == null) {
            throw new IllegalArgumentException("Team cannot be null.");
        }

        if (team.getCurrentPlayerCount() < 5) {
            throw new IllegalStateException("Team does not meet the tournament requirements.");
        }
    }

    public void validateDuplicateRegistration(Team team, Tournament tournament) {
        boolean alreadyRegistered = registrationRepository
                .existsByTeamIdAndTournamentId(team.getId(), tournament.getId());

        if (alreadyRegistered) {
            throw new IllegalStateException("This team is already registered for the selected tournament.");
        }
    }

    public void validateTournamentCapacity(Tournament tournament) {
        if (tournament.getCurrentRegistrationCount() >= tournament.getMaxTeams()) {
            throw new IllegalStateException("This tournament is fully booked.");
        }
    }

    @Transactional
    public Registration approveRegistration(Long registrationId) {
        Registration registration = registrationRepository.findById(registrationId)
                .orElseThrow(() -> new IllegalArgumentException("Registration not found."));

        registration.approveRegistration();

        return registrationRepository.save(registration);
    }

    @Transactional
    public Registration rejectRegistration(Long registrationId) {
        Registration registration = registrationRepository.findById(registrationId)
                .orElseThrow(() -> new IllegalArgumentException("Registration not found."));

        registration.reject();

        return registrationRepository.save(registration);
    }

    @Transactional
    public Registration checkInRegistration(Long registrationId) {
        Registration registration = registrationRepository.findById(registrationId)
                .orElseThrow(() -> new IllegalArgumentException("Registration not found."));

        registration.checkIn();

        return registrationRepository.save(registration);
    }
}