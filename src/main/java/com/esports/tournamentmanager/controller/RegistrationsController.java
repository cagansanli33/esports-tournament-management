package com.esports.tournamentmanager.controller;

import com.esports.tournamentmanager.model.entity.Registration;
import com.esports.tournamentmanager.service.RegistrationService;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;

@Controller
@RequiredArgsConstructor
public class RegistrationsController {

    private final RegistrationService registrationService;

    @FXML private TableView<Registration> registrationTable;
    @FXML private TableColumn<Registration, String> tournamentColumn;
    @FXML private TableColumn<Registration, String> teamColumn;
    @FXML private TableColumn<Registration, String> registrationDateColumn;
    @FXML private TableColumn<Registration, String> paymentDeadlineColumn;
    @FXML private TableColumn<Registration, String> paymentStatusColumn;
    @FXML private TableColumn<Registration, String> statusColumn;
    @FXML private Label messageLabel;

    @FXML
    public void initialize() {
        tournamentColumn.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getTournament().getName()));

        teamColumn.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getTeam().getName()));

        registrationDateColumn.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getRegistrationDate().toString()));

        paymentDeadlineColumn.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getPaymentDeadline().toString()));

        paymentStatusColumn.setCellValueFactory(data ->
                new SimpleStringProperty(
                        data.getValue().getPayment() == null
                                ? "NO PAYMENT"
                                : data.getValue().getPayment().getStatus().toString()
                ));

        statusColumn.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getStatus().toString()));

        refreshTable();
    }

    @FXML
    private void approveSelectedRegistration() {
        Registration selected = registrationTable.getSelectionModel().getSelectedItem();

        if (selected == null) {
            messageLabel.setText("Please select a registration.");
            return;
        }

        try {
            registrationService.approveRegistration(selected.getId());
            messageLabel.setText("Registration approved successfully.");
            refreshTable();
        } catch (RuntimeException exception) {
            messageLabel.setText(exception.getMessage());
        }
    }

    @FXML
    private void rejectSelectedRegistration() {
        Registration selected = registrationTable.getSelectionModel().getSelectedItem();

        if (selected == null) {
            messageLabel.setText("Please select a registration.");
            return;
        }

        try {
            registrationService.rejectRegistration(selected.getId());
            messageLabel.setText("Registration rejected successfully.");
            refreshTable();
        } catch (RuntimeException exception) {
            messageLabel.setText(exception.getMessage());
        }
    }

    @FXML
    private void checkInSelectedRegistration() {
        Registration selected = registrationTable.getSelectionModel().getSelectedItem();

        if (selected == null) {
            messageLabel.setText("Please select a registration.");
            return;
        }

        try {
            registrationService.checkInRegistration(selected.getId());
            messageLabel.setText("Registration checked in successfully.");
            refreshTable();
        } catch (RuntimeException exception) {
            messageLabel.setText(exception.getMessage());
        }
    }

    private void refreshTable() {
        registrationTable.setItems(FXCollections.observableArrayList(
                registrationService.findAllRegistrations()
        ));
    }
}