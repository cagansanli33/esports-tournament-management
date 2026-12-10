package com.esports.tournamentmanager.controller;

import com.esports.tournamentmanager.model.entity.Tournament;
import com.esports.tournamentmanager.service.TournamentService;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;

@Controller
@RequiredArgsConstructor
public class TournamentsController implements ViewDataReceiver<String> {

    private final TournamentService tournamentService;
    private final MainController mainController;

    @FXML
    private Label messageLabel;

    @FXML
    private TableView<Tournament> tournamentTable;

    @FXML
    private TableColumn<Tournament, String> nameColumn;

    @FXML
    private TableColumn<Tournament, String> gameColumn;

    @FXML
    private TableColumn<Tournament, String> startDateColumn;

    @FXML
    private TableColumn<Tournament, String> endDateColumn;

    @FXML
    private TableColumn<Tournament, String> deadlineColumn;

    @FXML
    private TableColumn<Tournament, String> feeColumn;

    @FXML
    private TableColumn<Tournament, String> capacityColumn;

    @FXML
    private TableColumn<Tournament, Void> actionColumn;

    @FXML
    public void initialize() {
        nameColumn.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getName()));

        gameColumn.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getGameTitle()));

        startDateColumn.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getStartDate().toString()));

        endDateColumn.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getEndDate().toString()));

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

        actionColumn.setCellFactory(column -> new TableCell<>() {
            private final Button button = new Button("View Details");

            {
                button.setStyle("-fx-background-color: #6c5ce7; -fx-text-fill: white; -fx-font-weight: bold;");
                button.setOnAction(event -> {
                    Tournament tournament = getTableView().getItems().get(getIndex());
                    mainController.showTournamentDetails(tournament.getId());
                });
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                setGraphic(empty ? null : button);
            }
        });

        refreshTable();
    }

    @Override
    public void setData(String message) {
        if (messageLabel != null) {
            messageLabel.setText(message);
        }
    }

    private void refreshTable() {
        tournamentTable.setItems(FXCollections.observableArrayList(
                tournamentService.findAllTournaments()
        ));
    }
}