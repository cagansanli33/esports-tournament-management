package com.esports.tournamentmanager.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.layout.BorderPane;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Controller;

import java.io.IOException;

@Controller
@RequiredArgsConstructor
public class MainController {

    private final ApplicationContext applicationContext;

    @FXML
    private BorderPane mainPane;

    @FXML
    public void initialize() {
        loadView("/fxml/dashboard-view.fxml");
    }

    @FXML
    private void showDashboard() {
        loadView("/fxml/dashboard-view.fxml");
    }

    @FXML
    private void showTournaments() {
        loadView("/fxml/tournaments-view.fxml");
    }

    @FXML
    private void showTeams() {
        loadView("/fxml/teams-view.fxml");
    }

    @FXML
    public void showPayments() {
        loadView("/fxml/payments-view.fxml");
    }

    public void showTournamentDetails(Long tournamentId) {
        loadView("/fxml/tournament-details-view.fxml", tournamentId);
    }

    public void showRegisterForTournament(Long tournamentId) {
        loadView("/fxml/register-view.fxml", tournamentId);
    }

    @FXML
    private void showRegistrations() {
        loadView("/fxml/registrations-view.fxml");
    }

    public void showTournamentsWithMessage(String message) {
        loadView("/fxml/tournaments-view.fxml", message);
    }

    private void loadView(String fxmlPath) {
        loadView(fxmlPath, null);
    }
    @FXML
    private void showSponsors() {
        loadView("/fxml/sponsors-view.fxml");
    }

    @FXML
    private void showMatches() {
        loadView("/fxml/matches-view.fxml");
    }

    private void loadView(String fxmlPath, Object data) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlPath));
            loader.setControllerFactory(applicationContext::getBean);
            Parent view = loader.load();

            Object controller = loader.getController();

            if (data != null && controller instanceof ViewDataReceiver<?> receiver) {
                @SuppressWarnings("unchecked")
                ViewDataReceiver<Object> typedReceiver = (ViewDataReceiver<Object>) receiver;
                typedReceiver.setData(data);
            }

            mainPane.setCenter(view);
        } catch (IOException e) {
            throw new RuntimeException("Could not load view: " + fxmlPath, e);
        }
    }
}