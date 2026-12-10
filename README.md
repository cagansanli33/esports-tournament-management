
# Esports Tournament Management System

A Java desktop application developed as part of my Computer Science studies at the Polish-Japanese Academy of Information Technology (PJAIT) in Warsaw.

I chose esports tournament management as the subject of this project to combine my interest in gaming with software development, database design and object-oriented programming.

![Dashboard](screenshots/dashboard.png)

## Features

- Dashboard with an overview of tournaments, teams, registrations, payments and matches.
- Tournament browsing with registration deadlines, entry fees and capacity information.
- Team and player roster management interface.
- Registration review with approval, rejection and check in options.
- Payment status tracking.
- Dedicated sections for matches and sponsors.
- Local database persistence.

## Technologies

- Java 21
- Spring Boot 4.1.0
- JavaFX 21.0.5
- FXML and CSS
- Spring Data JPA and Hibernate
- H2 Database
- Lombok
- Bean Validation
- Maven

## Screenshots

### Tournaments

![Tournaments](screenshots/tournaments.png)

### Teams and Players

![Teams](screenshots/teams.png)

### Registration Management

![Registrations](screenshots/registrations.png)

## Getting Started

### Requirements

- JDK 21 or newer
- IntelliJ IDEA

### Running the Application

1. Clone this repository.
2. Open the project in IntelliJ IDEA as a Maven project.
3. Allow Maven to resolve the project dependencies.
4. Open the Maven tool window.
5. Navigate to Plugins > spring-boot > spring-boot:run.
6. Run the application.

The application uses a local H2 database stored in the `data` directory.

## Project Documentation

The full 42-page project documentation covers:

- Software requirements and business rules
- Use case, class, activity and state diagrams
- System architecture and database design
- Graphical user interface prototypes
- Implementation specifications

[View Full Project Documentation (PDF)](docs/project-documentation.pdf)

## About the Project

This project was developed for the Modelling and Analysis of Information Systems (MAS) course at PJAIT. It combines software requirements analysis, UML modelling, database design, business logic and graphical user interface development.

## Author

Ali Cagan Sanli

Computer Science student at PJAIT, Warsaw, Poland.

GitHub: https://github.com/cagansanli33
