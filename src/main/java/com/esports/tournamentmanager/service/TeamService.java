package com.esports.tournamentmanager.service;

import com.esports.tournamentmanager.model.entity.Team;
import com.esports.tournamentmanager.repository.TeamRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TeamService {

    private final TeamRepository teamRepository;

    public List<Team> findAllTeams() {
        return teamRepository.findAllWithPlayersAndManager();
    }

}