package com.esports.tournamentmanager.controller;

import com.esports.tournamentmanager.model.entity.Match;
import com.esports.tournamentmanager.model.entity.Tournament;
import com.esports.tournamentmanager.service.MatchService;
import com.esports.tournamentmanager.service.TournamentService;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.util.StringConverter;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import java.time.format.DateTimeFormatter;

@Controller
@RequiredArgsConstructor
public class MatchesController {

    private final MatchService matchService;
    private final TournamentService tournamentService;

    @FXML private ComboBox<Tournament> tournamentComboBox;
    @FXML private TableView<Match> matchTable;
    @FXML private TableColumn<Match, String> tournamentColumn;
    @FXML private TableColumn<Match, String> firstTeamColumn;
    @FXML private TableColumn<Match, String> secondTeamColumn;
    @FXML private TableColumn<Match, String> scheduledDateColumn;
    @FXML private TableColumn<Match, String> statusColumn;
    @FXML private TableColumn<Match, String> resultColumn;
    @FXML private TableColumn<Match, String> venueColumn;
    @FXML private Label messageLabel;

    private static final DateTimeFormatter DATE_TIME_FORMATTER =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    @FXML
    public void initialize() {
        tournamentComboBox.setItems(FXCollections.observableArrayList(
                tournamentService.findAllTournaments()
        ));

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

        tournamentColumn.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getTournament().getName()));

        firstTeamColumn.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getFirstTeam().getName()));

        secondTeamColumn.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getSecondTeam().getName()));

        scheduledDateColumn.setCellValueFactory(data ->
                new SimpleStringProperty(
                        data.getValue().getScheduledDate().format(DATE_TIME_FORMATTER)
                ));

        statusColumn.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getStatus().toString()));

        resultColumn.setCellValueFactory(data ->
                new SimpleStringProperty(
                        data.getValue().getResult() == null ? "Not entered" : data.getValue().getResult()
                ));

        venueColumn.setCellValueFactory(data -> {
            Match match = data.getValue();

            if (match.isOnline()) {
                return new SimpleStringProperty("Online");
            }

            if (match.getVenue() == null) {
                return new SimpleStringProperty("No venue");
            }

            return new SimpleStringProperty(match.getVenue().getName());
        });

        if (!tournamentComboBox.getItems().isEmpty()) {
            tournamentComboBox.getSelectionModel().selectFirst();
        }

        refreshTable();
    }

    @FXML
    private void generateMatch() {
        Tournament selectedTournament = tournamentComboBox.getSelectionModel().getSelectedItem();

        if (selectedTournament == null) {
            messageLabel.setText("Please select a tournament.");
            return;
        }

        try {
            matchService.generateMatchForTournament(selectedTournament.getId());
            messageLabel.setText("Match generated successfully from checked-in teams.");
            refreshTable();
        } catch (RuntimeException exception) {
            messageLabel.setText(exception.getMessage());
        }
    }

    private void refreshTable() {
        matchTable.setItems(FXCollections.observableArrayList(
                matchService.findAllMatches()
        ));
    }
}