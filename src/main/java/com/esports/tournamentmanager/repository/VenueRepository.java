package com.esports.tournamentmanager.repository;

import com.esports.tournamentmanager.model.entity.Venue;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VenueRepository extends JpaRepository<Venue, Long> {
}