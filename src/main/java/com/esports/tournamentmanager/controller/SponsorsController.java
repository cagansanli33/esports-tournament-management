package com.esports.tournamentmanager.controller;

import com.esports.tournamentmanager.model.entity.Sponsorship;
import com.esports.tournamentmanager.service.SponsorshipService;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;

@Controller
@RequiredArgsConstructor
public class SponsorsController {

    private final SponsorshipService sponsorshipService;

    @FXML private TableView<Sponsorship> sponsorshipTable;
    @FXML private TableColumn<Sponsorship, String> sponsorNameColumn;
    @FXML private TableColumn<Sponsorship, String> sponsorEmailColumn;
    @FXML private TableColumn<Sponsorship, String> tournamentColumn;
    @FXML private TableColumn<Sponsorship, String> typeColumn;
    @FXML private TableColumn<Sponsorship, String> valueColumn;
    @FXML private TableColumn<Sponsorship, String> startDateColumn;

    @FXML
    public void initialize() {
        sponsorNameColumn.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getSponsor().getName()));

        sponsorEmailColumn.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getSponsor().getContactEmail()));

        tournamentColumn.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getTournament().getName()));

        typeColumn.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getSponsorshipType()));

        valueColumn.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getSponsorshipValue() + " PLN"));

        startDateColumn.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getStartDate().toString()));

        sponsorshipTable.setItems(FXCollections.observableArrayList(
                sponsorshipService.findAllSponsorships()
        ));
    }
}