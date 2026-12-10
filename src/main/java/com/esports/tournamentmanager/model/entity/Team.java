package com.esports.tournamentmanager.model.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

@Entity
@Table(name = "teams")
@Getter
@Setter
@NoArgsConstructor
public class Team {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(nullable = false)
    private String name;

    @NotBlank
    @Column(nullable = false)
    private String country;

    @Email
    @NotBlank
    @Column(nullable = false, unique = true)
    private String contactEmail;

    @NotNull
    @Column(nullable = false)
    private LocalDate createdDate;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "team_manager_id", nullable = false)
    private TeamManager teamManager;

    @OneToMany(mappedBy = "team")
    @MapKey(name = "rosterNumber")
    private Map<Integer, Player> playersByRosterNumber = new HashMap<>();

    public Team(String name, String country, String contactEmail, LocalDate createdDate, TeamManager teamManager) {
        this.name = name;
        this.country = country;
        this.contactEmail = contactEmail;
        this.createdDate = createdDate;
        this.teamManager = teamManager;
    }

    @Transient
    public int getCurrentPlayerCount() {
        return playersByRosterNumber.size();
    }

    public void addPlayer(Player player) {
        if (player == null) {
            throw new IllegalArgumentException("Player cannot be null.");
        }

        int rosterNumber = player.getRosterNumber();

        if (playersByRosterNumber.containsKey(rosterNumber)) {
            throw new IllegalArgumentException("Roster number already exists in this team.");
        }

        playersByRosterNumber.put(rosterNumber, player);
        player.setTeam(this);
    }

    public void removePlayer(int rosterNumber) {
        Player removedPlayer = playersByRosterNumber.remove(rosterNumber);

        if (removedPlayer != null) {
            removedPlayer.setTeam(null);
        }
    }

    public Player getPlayerByRosterNumber(int rosterNumber) {
        return playersByRosterNumber.get(rosterNumber);
    }

    public boolean hasPlayerWithRosterNumber(int rosterNumber) {
        return playersByRosterNumber.containsKey(rosterNumber);
    }
}