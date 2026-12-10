package com.esports.tournamentmanager.repository;

import com.esports.tournamentmanager.model.entity.Organizer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrganizerRepository extends JpaRepository<Organizer, Long> {
}