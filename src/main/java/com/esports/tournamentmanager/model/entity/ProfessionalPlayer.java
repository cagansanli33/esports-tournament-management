package com.esports.tournamentmanager.model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name = "professional_players")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ProfessionalPlayer extends Player {

    @Positive
    @Column(nullable = false)
    private double salary;

    @NotNull
    @Column(nullable = false)
    private LocalDate contractEndDate;

}