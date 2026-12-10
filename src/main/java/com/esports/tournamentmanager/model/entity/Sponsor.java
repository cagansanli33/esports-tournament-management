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
@Table(name = "sponsors")
@Getter
@Setter
@NoArgsConstructor
public class Sponsor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(nullable = false)
    private String name;

    @Email
    @NotBlank
    @Column(nullable = false)
    private String contactEmail;

    @OneToMany(mappedBy = "sponsor")
    private List<Sponsorship> sponsorships = new ArrayList<>();

    public Sponsor(String name, String contactEmail) {
        this.name = name;
        this.contactEmail = contactEmail;
    }

    public void addSponsorship(Sponsorship sponsorship) {
        if (sponsorship == null) {
            throw new IllegalArgumentException("Sponsorship cannot be null.");
        }

        if (!sponsorships.contains(sponsorship)) {
            sponsorships.add(sponsorship);
            sponsorship.setSponsor(this);
        }
    }

    public void removeSponsorship(Sponsorship sponsorship) {
        if (sponsorship == null) {
            throw new IllegalArgumentException("Sponsorship cannot be null.");
        }

        if (sponsorships.remove(sponsorship)) {
            sponsorship.setSponsor(null);
        }
    }
}