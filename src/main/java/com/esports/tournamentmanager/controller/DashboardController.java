package com.esports.tournamentmanager.controller;

import com.esports.tournamentmanager.model.entity.Tournament;
import com.esports.tournamentmanager.repository.MatchRepository;
import com.esports.tournamentmanager.repository.PaymentRepository;
import com.esports.tournamentmanager.repository.RegistrationRepository;
import com.esports.tournamentmanager.repository.TeamRepository;
import com.esports.tournamentmanager.repository.TournamentRepository;
import com.esports.tournamentmanager.service.TournamentService;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;

@Controller
@RequiredArgsConstructor
public class DashboardController {

    private final TournamentService tournamentService;
    private final TeamRepository teamRepository;
    private final TournamentRepository tournamentRepository;
    private final RegistrationRepository registrationRepository;
    private final PaymentRepository paymentRepository;
    private final MatchRepository matchRepository;

    @FXML private Label titleLabel;

    @FXML private Label teamsCountLabel;
    @FXML private Label tournamentsCountLabel;
    @FXML private Label registrationsCountLabel;
    @FXML private Label paymentsCountLabel;
    @FXML private Label matchesCountLabel;

    @FXML private TableView<Tournament> tournamentTable;
    @FXML private TableColumn<Tournament, String> nameColumn;
    @FXML private TableColumn<Tournament, String> gameColumn;
    @FXML private TableColumn<Tournament, String> deadlineColumn;
    @FXML private TableColumn<Tournament, String> feeColumn;
    @FXML private TableColumn<Tournament, String> capacityColumn;

    @FXML
    public void initialize() {
        titleLabel.setText("Dashboard");

        teamsCountLabel.setText(String.valueOf(teamRepository.count()));
        tournamentsCountLabel.setText(String.valueOf(tournamentRepository.count()));
        registrationsCountLabel.setText(String.valueOf(registrationRepository.count()));
        paymentsCountLabel.setText(String.valueOf(paymentRepository.count()));
        matchesCountLabel.setText(String.valueOf(matchRepository.count()));

        nameColumn.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getName()));

        gameColumn.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getGameTitle()));

        deadlineColumn.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getRegistrationDeadline().toString()));

        feeColumn.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getRegistrationFee() + " PLN"));

        capacityColumn.setCellValueFactory(data ->
                new SimpleStringProperty(
                        data.getValue().getCurrentRegistrationCount()
                                + " / "
                                + data.getValue().getMaxTeams()
                ));

        tournamentTable.setItems(FXCollections.observableArrayList(
                tournamentService.findAllTournaments()
        ));
    }
}