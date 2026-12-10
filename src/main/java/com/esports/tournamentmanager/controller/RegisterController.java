package com.esports.tournamentmanager.controller;

import com.esports.tournamentmanager.model.entity.Registration;
import com.esports.tournamentmanager.model.entity.Team;
import com.esports.tournamentmanager.model.entity.Tournament;
import com.esports.tournamentmanager.model.enums.PaymentMethod;
import com.esports.tournamentmanager.service.RegistrationService;
import com.esports.tournamentmanager.service.TeamService;
import com.esports.tournamentmanager.service.TournamentService;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.util.StringConverter;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;

@Controller
@RequiredArgsConstructor
public class RegisterController implements ViewDataReceiver<Long> {

    private final TeamService teamService;
    private final TournamentService tournamentService;
    private final MainController mainController;
    private final RegistrationService registrationService;

    @FXML
    private ComboBox<Team> teamComboBox;

    @FXML
    private ComboBox<Tournament> tournamentComboBox;

    @FXML
    private ComboBox<PaymentMethod> paymentMethodComboBox;

    @FXML
    private Label tournamentInfoLabel;

    @FXML
    private Label teamInfoLabel;

    @FXML
    private Label resultLabel;

    @Override
    public void setData(Long tournamentId) {

        for (Tournament tournament : tournamentComboBox.getItems()) {
            if (tournament.getId().equals(tournamentId)) {
                tournamentComboBox.getSelectionModel().select(tournament);
                updateTournamentInfo();
                break;
            }
        }
    }

    @FXML
    public void initialize() {
        teamComboBox.setItems(FXCollections.observableArrayList(teamService.findAllTeams()));
        tournamentComboBox.setItems(FXCollections.observableArrayList(tournamentService.findAllTournaments()));
        paymentMethodComboBox.setItems(FXCollections.observableArrayList(PaymentMethod.values()));

        teamComboBox.setConverter(new StringConverter<>() {
            @Override
            public String toString(Team team) {
                return team == null ? "" : team.getName();
            }

            @Override
            public Team fromString(String string) {
                return null;
            }
        });

        tournamentComboBox.setConverter(new StringConverter<>() {
            @Override
            public String toString(Tournament tournament) {
                return tournament == null ? "" : tournament.getName();
            }

            @Override
            public Tournament fromString(String string) {
                return null;
            }
        });

        teamComboBox.setOnAction(event -> updateTeamInfo());
        tournamentComboBox.setOnAction(event -> updateTournamentInfo());

        if (!teamComboBox.getItems().isEmpty()) {
            teamComboBox.getSelectionModel().selectFirst();
        }

        if (!tournamentComboBox.getItems().isEmpty()) {
            tournamentComboBox.getSelectionModel().selectFirst();
        }

        paymentMethodComboBox.getSelectionModel().select(PaymentMethod.CARD);

        updateTeamInfo();
        updateTournamentInfo();
    }

    @FXML
    private void backToTournamentDetails() {
        Tournament selectedTournament = tournamentComboBox.getSelectionModel().getSelectedItem();

        if (selectedTournament != null) {
            mainController.showTournamentDetails(selectedTournament.getId());
        }
    }
    @FXML
    private void submitRegistration() {
        Team selectedTeam = teamComboBox.getSelectionModel().getSelectedItem();
        Tournament selectedTournament = tournamentComboBox.getSelectionModel().getSelectedItem();
        PaymentMethod selectedPaymentMethod = paymentMethodComboBox.getSelectionModel().getSelectedItem();

        if (selectedTeam == null || selectedTournament == null || selectedPaymentMethod == null) {
            resultLabel.setText("Please select a team, tournament, and payment method.");
            return;
        }

        try {
            Registration registration = registrationService.registerTeamForTournament(
                    selectedTeam.getId(),
                    selectedTournament.getId(),
                    selectedPaymentMethod
            );

            mainController.showPayments();

            tournamentComboBox.setItems(FXCollections.observableArrayList(tournamentService.findAllTournaments()));
            updateTournamentInfo();

        } catch (RuntimeException exception) {
            String message = exception.getMessage();

            if (message.contains("already registered")) {
                mainController.showTournamentsWithMessage("Team already registered.");
            } else if (message.contains("closed")) {
                mainController.showTournamentsWithMessage("Registration is closed.");
            } else if (message.contains("requirements")) {
                mainController.showTournamentsWithMessage("Team does not meet requirements.");
            } else if (message.contains("fully booked")) {
                mainController.showTournamentsWithMessage("Tournament is full.");
            } else {
                resultLabel.setText(message);
            }
        }
        }

    private void updateTeamInfo() {
        Team team = teamComboBox.getSelectionModel().getSelectedItem();

        if (team == null) {
            teamInfoLabel.setText("No team selected.");
            return;
        }

        teamInfoLabel.setText(
                "Country: " + team.getCountry()
                        + " | Contact: " + team.getContactEmail()
                        + " | Players: " + team.getCurrentPlayerCount()
        );
    }

    private void updateTournamentInfo() {
        Tournament tournament = tournamentComboBox.getSelectionModel().getSelectedItem();

        if (tournament == null) {
            tournamentInfoLabel.setText("No tournament selected.");
            return;
        }

        tournamentInfoLabel.setText(
                "Game: " + tournament.getGameTitle()
                        + " | Deadline: " + tournament.getRegistrationDeadline()
                        + " | Fee: " + tournament.getRegistrationFee() + " PLN"
                        + " | Capacity: " + tournament.getCurrentRegistrationCount()
                        + " / " + tournament.getMaxTeams()
        );
    }
}