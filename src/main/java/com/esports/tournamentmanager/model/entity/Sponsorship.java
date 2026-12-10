package com.esports.tournamentmanager.model.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name = "sponsorships")
@Getter
@Setter
@NoArgsConstructor
public class Sponsorship {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(nullable = false)
    private String sponsorshipType;

    @PositiveOrZero
    @Column(nullable = false)
    private double sponsorshipValue;

    @NotNull
    @Column(nullable = false)
    private LocalDate startDate;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "sponsor_id", nullable = false)
    private Sponsor sponsor;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "tournament_id", nullable = false)
    private Tournament tournament;

    public Sponsorship(String sponsorshipType,
                       double sponsorshipValue,
                       LocalDate startDate,
                       Sponsor sponsor,
                       Tournament tournament) {
        this.sponsorshipType = sponsorshipType;
        this.sponsorshipValue = sponsorshipValue;
        this.startDate = startDate;
        this.sponsor = sponsor;
        this.tournament = tournament;
    }
}