package com.esports.tournamentmanager.config;

import com.esports.tournamentmanager.model.entity.*;
import com.esports.tournamentmanager.model.enums.PaymentMethod;
import com.esports.tournamentmanager.repository.*;
import com.esports.tournamentmanager.service.RegistrationService;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.time.LocalDate;


@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final OrganizerRepository organizerRepository;
    private final TeamManagerRepository teamManagerRepository;
    private final TeamRepository teamRepository;
    private final PlayerRepository playerRepository;
    private final TournamentRepository tournamentRepository;
    private final SponsorRepository sponsorRepository;
    private final SponsorshipRepository sponsorshipRepository;
    private final VenueRepository venueRepository;
    private final RegistrationRepository registrationRepository;
    private final RegistrationService registrationService;

    @Override
    public void run(String... args) {
        if (tournamentRepository.count() > 0) {
            return;
        }

        Organizer organizer = new Organizer(
                "Marek",
                "Nowak",
                "organizer@warsawleague.com",
                "Tournament Organizer"
        );
        organizerRepository.save(organizer);

        TeamManager teamManager = new TeamManager(
                "Ali",
                "Sanli",
                "manager@galaesports.com",
                "+48 500 100 200"
        );
        teamManagerRepository.save(teamManager);

        Team galatasaray = new Team(
                "Galatasaray eSports",
                "Turkey",
                "manager@galaesports.com",
                LocalDate.now().minusMonths(6),
                teamManager
        );

        Team warsawTitans = new Team(
                "Warsaw Titans",
                "Poland",
                "contact@warsawtitans.com",
                LocalDate.now().minusMonths(3),
                teamManager
        );

        teamManager.addTeam(galatasaray);
        teamManager.addTeam(warsawTitans);

        teamRepository.save(galatasaray);
        teamRepository.save(warsawTitans);

        CasualPlayer player1 = new CasualPlayer();
        player1.setRosterNumber(10);
        player1.setNickname("Caginho");
        player1.setEmail("caginho@galaesports.com");
        player1.setBirthDate(LocalDate.of(2003, 5, 12));
        player1.setGameRole("Duelist");
        player1.setJoinDate(LocalDate.now().minusMonths(5));
        player1.setMonthlyPlayHours(80);

        ProfessionalPlayer player2 = new ProfessionalPlayer();
        player2.setRosterNumber(7);
        player2.setNickname("Eagle");
        player2.setEmail("eagle@galaesports.com");
        player2.setBirthDate(LocalDate.of(2001, 9, 3));
        player2.setGameRole("Controller");
        player2.setJoinDate(LocalDate.now().minusMonths(4));
        player2.setSalary(3500.0);
        player2.setContractEndDate(LocalDate.now().plusYears(1));

        CasualPlayer player3 = new CasualPlayer();
        player3.setRosterNumber(11);
        player3.setNickname("Storm");
        player3.setEmail("storm@galaesports.com");
        player3.setBirthDate(LocalDate.of(2002, 2, 20));
        player3.setGameRole("Initiator");
        player3.setJoinDate(LocalDate.now().minusMonths(4));
        player3.setMonthlyPlayHours(65);

        CasualPlayer player4 = new CasualPlayer();
        player4.setRosterNumber(5);
        player4.setNickname("Blade");
        player4.setEmail("blade@galaesports.com");
        player4.setBirthDate(LocalDate.of(2004, 1, 15));
        player4.setGameRole("Sentinel");
        player4.setJoinDate(LocalDate.now().minusMonths(2));
        player4.setMonthlyPlayHours(70);

        ProfessionalPlayer player5 = new ProfessionalPlayer();
        player5.setRosterNumber(1);
        player5.setNickname("Captain");
        player5.setEmail("captain@galaesports.com");
        player5.setBirthDate(LocalDate.of(2000, 11, 8));
        player5.setGameRole("Flex");
        player5.setJoinDate(LocalDate.now().minusMonths(6));
        player5.setSalary(4200.0);
        player5.setContractEndDate(LocalDate.now().plusYears(2));

        galatasaray.addPlayer(player1);
        galatasaray.addPlayer(player2);
        galatasaray.addPlayer(player3);
        galatasaray.addPlayer(player4);
        galatasaray.addPlayer(player5);

        playerRepository.save(player1);
        playerRepository.save(player2);
        playerRepository.save(player3);
        playerRepository.save(player4);
        playerRepository.save(player5);

        CasualPlayer titanPlayer = new CasualPlayer();
        titanPlayer.setRosterNumber(3);
        titanPlayer.setNickname("Vistula");
        titanPlayer.setEmail("vistula@warsawtitans.com");
        titanPlayer.setBirthDate(LocalDate.of(2004, 4, 4));
        titanPlayer.setGameRole("Duelist");
        titanPlayer.setJoinDate(LocalDate.now().minusMonths(1));
        titanPlayer.setMonthlyPlayHours(40);

        warsawTitans.addPlayer(titanPlayer);
        playerRepository.save(titanPlayer);

        TeamManager fenerbahceManager = new TeamManager(
                "Ismail",
                "Kartal",
                "ismail.kartal@fenerbahceesports.com",
                "+90 555 190 1907"
        );
        teamManagerRepository.save(fenerbahceManager);

        Team fenerbahce = new Team(
                "FenerbahceEsports",
                "Turkey",
                "contact@fenerbahceesports.com",
                LocalDate.now().minusMonths(4),
                fenerbahceManager
        );

        fenerbahceManager.addTeam(fenerbahce);
        teamRepository.save(fenerbahce);

        ProfessionalPlayer fbPlayer1 = new ProfessionalPlayer();
        fbPlayer1.setRosterNumber(1);
        fbPlayer1.setNickname("mertmuldur");
        fbPlayer1.setEmail("mertmuldur@fenerbahceesports.com");
        fbPlayer1.setBirthDate(LocalDate.of(1999, 4, 3));
        fbPlayer1.setGameRole("Sentinel");
        fbPlayer1.setJoinDate(LocalDate.now().minusMonths(4));
        fbPlayer1.setSalary(3000.0);
        fbPlayer1.setContractEndDate(LocalDate.now().plusYears(1));

        ProfessionalPlayer fbPlayer2 = new ProfessionalPlayer();
        fbPlayer2.setRosterNumber(2);
        fbPlayer2.setNickname("edersonmoraes");
        fbPlayer2.setEmail("edersonmoraes@fenerbahceesports.com");
        fbPlayer2.setBirthDate(LocalDate.of(1998, 8, 17));
        fbPlayer2.setGameRole("Controller");
        fbPlayer2.setJoinDate(LocalDate.now().minusMonths(4));
        fbPlayer2.setSalary(3200.0);
        fbPlayer2.setContractEndDate(LocalDate.now().plusYears(1));

        CasualPlayer fbPlayer3 = new CasualPlayer();
        fbPlayer3.setRosterNumber(3);
        fbPlayer3.setNickname("xxArchiexx");
        fbPlayer3.setEmail("xxarchiexx@fenerbahceesports.com");
        fbPlayer3.setBirthDate(LocalDate.of(2002, 6, 12));
        fbPlayer3.setGameRole("Duelist");
        fbPlayer3.setJoinDate(LocalDate.now().minusMonths(3));
        fbPlayer3.setMonthlyPlayHours(90);

        ProfessionalPlayer fbPlayer4 = new ProfessionalPlayer();
        fbPlayer4.setRosterNumber(4);
        fbPlayer4.setNickname("NathanAke34");
        fbPlayer4.setEmail("nathanake34@fenerbahceesports.com");
        fbPlayer4.setBirthDate(LocalDate.of(2000, 2, 18));
        fbPlayer4.setGameRole("Initiator");
        fbPlayer4.setJoinDate(LocalDate.now().minusMonths(3));
        fbPlayer4.setSalary(2800.0);
        fbPlayer4.setContractEndDate(LocalDate.now().plusYears(1));

        CasualPlayer fbPlayer5 = new CasualPlayer();
        fbPlayer5.setRosterNumber(5);
        fbPlayer5.setNickname("ERO");
        fbPlayer5.setEmail("ero@fenerbahceesports.com");
        fbPlayer5.setBirthDate(LocalDate.of(2001, 10, 25));
        fbPlayer5.setGameRole("Flex");
        fbPlayer5.setJoinDate(LocalDate.now().minusMonths(2));
        fbPlayer5.setMonthlyPlayHours(75);

        fenerbahce.addPlayer(fbPlayer1);
        fenerbahce.addPlayer(fbPlayer2);
        fenerbahce.addPlayer(fbPlayer3);
        fenerbahce.addPlayer(fbPlayer4);
        fenerbahce.addPlayer(fbPlayer5);

        playerRepository.save(fbPlayer1);
        playerRepository.save(fbPlayer2);
        playerRepository.save(fbPlayer3);
        playerRepository.save(fbPlayer4);
        playerRepository.save(fbPlayer5);

        Tournament winterCup = new Tournament(
                "Warsaw Esports Winter Cup 2026",
                "Valorant",
                LocalDate.now().plusDays(20),
                LocalDate.now().plusDays(22),
                LocalDate.now().plusDays(10),
                16,
                120.0,
                5000.0,
                organizer
        );

        Tournament cs2Challenge = new Tournament(
                "Poland CS2 Challenge",
                "Counter-Strike 2",
                LocalDate.now().plusDays(35),
                LocalDate.now().plusDays(37),
                LocalDate.now().plusDays(25),
                12,
                100.0,
                3000.0,
                organizer
        );

        tournamentRepository.save(winterCup);
        tournamentRepository.save(cs2Challenge);
        Tournament fullTournament = new Tournament(
                "One Slot Invitational",
                "Valorant",
                LocalDate.now().plusDays(15),
                LocalDate.now().plusDays(16),
                LocalDate.now().plusDays(7),
                1,
                80.0,
                1000.0,
                organizer
        );

        Tournament closedTournament = new Tournament(
                "Closed Registration Cup",
                "League of Legends",
                LocalDate.now().plusDays(12),
                LocalDate.now().plusDays(14),
                LocalDate.now().minusDays(1),
                8,
                90.0,
                1500.0,
                organizer
        );

        tournamentRepository.save(fullTournament);
        tournamentRepository.save(closedTournament);

        if (!registrationRepository.existsByTeamIdAndTournamentId(galatasaray.getId(), fullTournament.getId())) {
            registrationService.registerTeamForTournament(
                    galatasaray.getId(),
                    fullTournament.getId(),
                    PaymentMethod.CARD
            );
        }
        Registration expiredRegistration = new Registration(
                LocalDate.now().minusDays(10),
                LocalDate.now().minusDays(5),
                warsawTitans,
                cs2Challenge
        );

        Payment expiredPayment = new Payment(
                cs2Challenge.getRegistrationFee(),
                PaymentMethod.BANK_TRANSFER,
                expiredRegistration
        );

        expiredRegistration.assignPayment(expiredPayment);
        cs2Challenge.addRegistration(expiredRegistration);

        registrationRepository.save(expiredRegistration);

        Sponsor sponsor = new Sponsor(
                "RedBull Gaming",
                "sponsor@redbullgaming.com"
        );
        sponsorRepository.save(sponsor);

        Sponsorship sponsorship = new Sponsorship(
                "Financial Support",
                2000.0,
                LocalDate.now(),
                sponsor,
                winterCup
        );
        sponsorshipRepository.save(sponsorship);

        sponsor.addSponsorship(sponsorship);
        winterCup.addSponsorship(sponsorship);

        Venue venue1 = new Venue(
                "Warsaw Esports Arena",
                "Warsaw, Poland",
                5200
        );

        Venue venue2 = new Venue(
                "National Esports Stadium",
                "Warsaw, Poland",
                10000
        );

        Venue venue3 = new Venue(
                "PJAIT Gaming Hall",
                "Warsaw, Poland",
                200
        );

        venueRepository.save(venue1);
        venueRepository.save(venue2);
        venueRepository.save(venue3);

        if (!registrationRepository.existsByTeamIdAndTournamentId(galatasaray.getId(), winterCup.getId())) {
            registrationService.registerTeamForTournament(
                    galatasaray.getId(),
                    winterCup.getId(),
                    PaymentMethod.CARD
            );
        }
    }
}