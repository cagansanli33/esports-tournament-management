package com.esports.tournamentmanager.model.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "tournaments")
@Getter
@Setter
@NoArgsConstructor
public class Tournament {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(nullable = false)
    private String name;

    @NotBlank
    @Column(nullable = false)
    private String gameTitle;

    @NotNull
    @Column(nullable = false)
    private LocalDate startDate;

    @NotNull
    @Column(nullable = false)
    private LocalDate endDate;

    @NotNull
    @Column(nullable = false)
    private LocalDate registrationDeadline;

    @Min(1)
    @Column(nullable = false)
    private int maxTeams;

    @PositiveOrZero
    @Column(nullable = false)
    private double registrationFee;

    @PositiveOrZero
    @Column(nullable = false)
    private double prizePool;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "organizer_id", nullable = false)
    private Organizer organizer;

    @OneToMany(mappedBy = "tournament")
    private List<Registration> registrations = new ArrayList<>();

    @OneToMany(mappedBy = "tournament")
    private List<Match> matches = new ArrayList<>();

    @OneToMany(mappedBy = "tournament")
    private List<Sponsorship> sponsorships = new ArrayList<>();

    public Tournament(String name,
                      String gameTitle,
                      LocalDate startDate,
                      LocalDate endDate,
                      LocalDate registrationDeadline,
                      int maxTeams,
                      double registrationFee,
                      double prizePool,
                      Organizer organizer) {
        this.name = name;
        this.gameTitle = gameTitle;
        this.startDate = startDate;
        this.endDate = endDate;
        this.registrationDeadline = registrationDeadline;
        this.maxTeams = maxTeams;
        this.registrationFee = registrationFee;
        this.prizePool = prizePool;
        this.organizer = organizer;
    }

    @Transient
    public int getCurrentRegistrationCount() {
        return registrations.size();
    }

    public void addRegistration(Registration registration) {
        if (registration == null) {
            throw new IllegalArgumentException("Registration cannot be null.");
        }

        if (!registrations.contains(registration)) {
            registrations.add(registration);
            registration.setTournament(this);
        }
    }

    public void removeRegistration(Registration registration) {
        if (registration == null) {
            throw new IllegalArgumentException("Registration cannot be null.");
        }

        if (registrations.remove(registration)) {
            registration.setTournament(null);
        }
    }

    public void addMatch(Match match) {
        if (match == null) {
            throw new IllegalArgumentException("Match cannot be null.");
        }

        if (!matches.contains(match)) {
            matches.add(match);
            match.setTournament(this);
        }
    }

    public void removeMatch(Match match) {
        if (match == null) {
            throw new IllegalArgumentException("Match cannot be null.");
        }

        if (matches.remove(match)) {
            match.setTournament(null);
        }
    }

    public void addSponsorship(Sponsorship sponsorship) {
        if (sponsorship == null) {
            throw new IllegalArgumentException("Sponsorship cannot be null.");
        }

        if (!sponsorships.contains(sponsorship)) {
            sponsorships.add(sponsorship);
            sponsorship.setTournament(this);
        }
    }

    public void removeSponsorship(Sponsorship sponsorship) {
        if (sponsorship == null) {
            throw new IllegalArgumentException("Sponsorship cannot be null.");
        }

        if (sponsorships.remove(sponsorship)) {
            sponsorship.setTournament(null);
        }
    }
}