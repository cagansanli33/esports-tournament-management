package com.esports.tournamentmanager.controller;

import com.esports.tournamentmanager.model.entity.Tournament;
import com.esports.tournamentmanager.service.TournamentService;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;

@Controller
@RequiredArgsConstructor
public class TournamentDetailsController implements ViewDataReceiver<Long> {

    private final TournamentService tournamentService;
    private final MainController mainController;

    private Tournament tournament;

    @FXML private Label nameLabel;
    @FXML private Label gameLabel;
    @FXML private Label datesLabel;
    @FXML private Label deadlineLabel;
    @FXML private Label feeLabel;
    @FXML private Label prizePoolLabel;
    @FXML private Label capacityLabel;
    @FXML private Label requirementsLabel;

    @Override
    public void setData(Long tournamentId) {
        this.tournament = tournamentService.findTournamentById(tournamentId);

        nameLabel.setText(tournament.getName());
        gameLabel.setText("Game: " + tournament.getGameTitle());
        datesLabel.setText("Dates: " + tournament.getStartDate() + " - " + tournament.getEndDate());
        deadlineLabel.setText("Registration deadline: " + tournament.getRegistrationDeadline());
        feeLabel.setText("Registration fee: " + tournament.getRegistrationFee() + " PLN");
        prizePoolLabel.setText("Prize pool: " + tournament.getPrizePool() + " PLN");
        capacityLabel.setText("Capacity: " + tournament.getCurrentRegistrationCount() + " / " + tournament.getMaxTeams());

        requirementsLabel.setText(
                "Tournament Requirements:\n"
                        + "- Team must have at least 5 players.\n"
                        + "- Team must not already be registered for this tournament.\n"
                        + "- Tournament registration must still be open.\n"
                        + "- Tournament capacity must be available."
        );
    }

    @FXML
    private void registerTeam() {
        mainController.showRegisterForTournament(tournament.getId());
    }

    @FXML
    private void backToTournaments() {
        mainController.showTournamentsWithMessage("");
    }
}