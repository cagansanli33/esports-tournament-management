package com.esports.tournamentmanager.controller;

import com.esports.tournamentmanager.model.entity.Player;
import com.esports.tournamentmanager.model.entity.Team;
import com.esports.tournamentmanager.service.TeamService;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;

@Controller
@RequiredArgsConstructor
public class TeamsController {

    private final TeamService teamService;

    @FXML
    private TableView<Team> teamTable;

    @FXML
    private TableColumn<Team, String> nameColumn;

    @FXML
    private TableColumn<Team, String> countryColumn;

    @FXML
    private TableColumn<Team, String> contactEmailColumn;

    @FXML
    private TableColumn<Team, String> createdDateColumn;

    @FXML
    private TableColumn<Team, String> playerCountColumn;

    @FXML
    private TableView<Player> playerTable;

    @FXML
    private TableColumn<Player, String> rosterNumberColumn;

    @FXML
    private TableColumn<Player, String> nicknameColumn;

    @FXML
    private TableColumn<Player, String> emailColumn;

    @FXML
    private TableColumn<Player, String> roleColumn;

    @FXML
    public void initialize() {
        nameColumn.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getName()));

        countryColumn.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getCountry()));

        contactEmailColumn.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getContactEmail()));

        createdDateColumn.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getCreatedDate().toString()));

        playerCountColumn.setCellValueFactory(data ->
                new SimpleStringProperty(String.valueOf(data.getValue().getCurrentPlayerCount())));

        rosterNumberColumn.setCellValueFactory(data ->
                new SimpleStringProperty(String.valueOf(data.getValue().getRosterNumber())));

        nicknameColumn.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getNickname()));

        emailColumn.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getEmail()));

        roleColumn.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getGameRole()));

        teamTable.setItems(FXCollections.observableArrayList(teamService.findAllTeams()));

        teamTable.getSelectionModel().selectedItemProperty().addListener((obs, oldTeam, selectedTeam) -> {
            if (selectedTeam != null) {
                playerTable.setItems(FXCollections.observableArrayList(
                        selectedTeam.getPlayersByRosterNumber().values()
                ));
            }
        });

        if (!teamTable.getItems().isEmpty()) {
            teamTable.getSelectionModel().selectFirst();
        }
    }
}