package com.esports.tournamentmanager.service;

import com.esports.tournamentmanager.model.entity.Tournament;
import com.esports.tournamentmanager.repository.TournamentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TournamentService {

    private final TournamentRepository tournamentRepository;

    public List<Tournament> findAllTournaments() {
        return tournamentRepository.findAllWithRegistrations();
    }

    public Tournament findTournamentById(Long id) {
        return tournamentRepository.findByIdWithRegistrations(id)
                .orElseThrow(() -> new IllegalArgumentException("Tournament not found."));
    }
}