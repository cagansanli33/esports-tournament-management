package com.esports.tournamentmanager.model.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "organizers")
@Getter
@Setter
@NoArgsConstructor
public class Organizer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(nullable = false)
    private String firstName;

    @NotBlank
    @Column(nullable = false)
    private String lastName;

    @Email
    @NotBlank
    @Column(nullable = false, unique = true)
    private String email;

    @NotBlank
    @Column(nullable = false)
    private String role;

    @OneToMany(mappedBy = "organizer")
    private List<Tournament> tournaments = new ArrayList<>();

    public Organizer(String firstName,
                     String lastName,
                     String email,
                     String role) {

        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.role = role ;
    }

    public void addTournament(Tournament tournament) {

        if (tournament == null) {
            throw new IllegalArgumentException("Tournament cannot be null.");
        }

        if (!tournaments.contains(tournament)) {

            tournaments.add(tournament);
            tournament.setOrganizer(this);

        }

    }

    public void removeTournament(Tournament tournament) {

        if (tournament == null) {
            throw new IllegalArgumentException("Tournament cannot be null.");
        }

        if (tournaments.remove(tournament)) {

            tournament.setOrganizer(null);

        }

    }

}