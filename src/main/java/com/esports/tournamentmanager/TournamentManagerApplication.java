package com.esports.tournamentmanager;

import com.esports.tournamentmanager.config.JavaFxApplication;
import javafx.application.Application;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class TournamentManagerApplication {

	public static void main(String[] args) {
		Application.launch(JavaFxApplication.class, args);
	}
}