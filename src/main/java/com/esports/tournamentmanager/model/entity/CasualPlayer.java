package com.esports.tournamentmanager.model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Min;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "casual_players")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CasualPlayer extends Player {

    @Min(0)
    @Column(nullable = false)
    private int monthlyPlayHours;

}