package com.esports.tournamentmanager.controller;

import com.esports.tournamentmanager.model.entity.Payment;
import com.esports.tournamentmanager.service.PaymentService;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;

@Controller
@RequiredArgsConstructor
public class PaymentsController {

    private final PaymentService paymentService;

    @FXML private TableView<Payment> paymentTable;
    @FXML private TableColumn<Payment, String> tournamentColumn;
    @FXML private TableColumn<Payment, String> teamColumn;
    @FXML private TableColumn<Payment, String> amountColumn;
    @FXML private TableColumn<Payment, String> methodColumn;
    @FXML private TableColumn<Payment, String> paymentStatusColumn;
    @FXML private TableColumn<Payment, String> registrationStatusColumn;
    @FXML private Label messageLabel;

    @FXML
    public void initialize() {
        paymentService.updateExpiredPayments();
        tournamentColumn.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getRegistration().getTournament().getName()));

        teamColumn.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getRegistration().getTeam().getName()));

        amountColumn.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getAmount() + " PLN"));

        methodColumn.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getMethod().toString()));

        paymentStatusColumn.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getStatus().toString()));

        registrationStatusColumn.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getRegistration().getStatus().toString()));

        refreshTable();
    }

    @FXML
    private void completeSelectedPayment() {
        Payment selectedPayment = paymentTable.getSelectionModel().getSelectedItem();

        if (selectedPayment == null) {
            messageLabel.setText("Please select a payment.");
            return;
        }

        try {
            paymentService.completePayment(
                    selectedPayment.getRegistration().getId(),
                    selectedPayment.getMethod()
            );

            messageLabel.setText("Payment completed successfully. Registration is ready for organizer approval.");
            refreshTable();

        } catch (RuntimeException exception) {
            messageLabel.setText(exception.getMessage());
        }
    }

    private void refreshTable() {
        paymentTable.setItems(FXCollections.observableArrayList(
                paymentService.findAllPayments()
        ));
    }
}