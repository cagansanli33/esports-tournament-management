package com.esports.tournamentmanager.model.entity;

import com.esports.tournamentmanager.model.enums.MatchStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "matches")
@Getter
@Setter
@NoArgsConstructor
public class Match {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    @Column(nullable = false)
    private LocalDateTime scheduledDate;

    @Column(nullable = true)
    private String result;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private MatchStatus status;

    @Column(nullable = false)
    private boolean isOnline;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "tournament_id", nullable = false)
    private Tournament tournament;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "first_team_id", nullable = false)
    private Team firstTeam;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "second_team_id", nullable = false)
    private Team secondTeam;

    @ManyToOne(fetch = FetchType.LAZY, optional = true)
    @JoinColumn(name = "venue_id", nullable = true)
    private Venue venue;

    public Match(LocalDateTime scheduledDate,
                 boolean isOnline,
                 Tournament tournament,
                 Team firstTeam,
                 Team secondTeam,
                 Venue venue) {

        if (firstTeam == null || secondTeam == null) {
            throw new IllegalArgumentException("Match must involve exactly two teams.");
        }

        if (firstTeam.equals(secondTeam)) {
            throw new IllegalArgumentException("A team cannot play against itself.");
        }

        if (isOnline && venue != null) {
            throw new IllegalArgumentException("Online matches do not require a venue.");
        }

        this.scheduledDate = scheduledDate;
        this.isOnline = isOnline;
        this.tournament = tournament;
        this.firstTeam = firstTeam;
        this.secondTeam = secondTeam;
        this.venue = venue;
        this.status = MatchStatus.SCHEDULED;
    }

}