package com.esports.tournamentmanager.service;

import com.esports.tournamentmanager.model.entity.Sponsorship;
import com.esports.tournamentmanager.repository.SponsorshipRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SponsorshipService {

    private final SponsorshipRepository sponsorshipRepository;

    public List<Sponsorship> findAllSponsorships() {
        return sponsorshipRepository.findAllWithSponsorAndTournament();
    }
}