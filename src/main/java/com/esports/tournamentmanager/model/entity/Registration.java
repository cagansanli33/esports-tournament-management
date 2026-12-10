package com.esports.tournamentmanager.model.entity;

import com.esports.tournamentmanager.model.enums.RegistrationStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(
        name = "registrations",
        uniqueConstraints = {
                @UniqueConstraint(columnNames = {"team_id", "tournament_id"})
        }
)
@Getter
@Setter
@NoArgsConstructor
public class Registration {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    @Column(nullable = false)
    private LocalDate registrationDate;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private RegistrationStatus status;

    @NotNull
    @Column(nullable = false)
    private LocalDate paymentDeadline;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "team_id", nullable = false)
    private Team team;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "tournament_id", nullable = false)
    private Tournament tournament;

    @OneToOne(mappedBy = "registration", cascade = CascadeType.ALL, orphanRemoval = true)
    private Payment payment;

    public Registration(LocalDate registrationDate,
                        LocalDate paymentDeadline,
                        Team team,
                        Tournament tournament) {

        if (team == null) {
            throw new IllegalArgumentException("Team cannot be null.");
        }

        if (tournament == null) {
            throw new IllegalArgumentException("Tournament cannot be null.");
        }

        this.registrationDate = registrationDate;
        this.paymentDeadline = paymentDeadline;
        this.team = team;
        this.tournament = tournament;
        this.status = RegistrationStatus.PENDING;
    }

    public void assignPayment(Payment payment) {
        if (payment == null) {
            throw new IllegalArgumentException("Payment cannot be null.");
        }

        this.payment = payment;
        payment.setRegistration(this);
    }

    public void approveRegistration() {
        if (status != RegistrationStatus.PENDING) {
            throw new IllegalStateException("Only pending registrations can be approved.");
        }

        if (payment == null || !payment.isCompleted()) {
            throw new IllegalStateException("Registration cannot be approved before payment is completed.");
        }

        status = RegistrationStatus.CONFIRMED;
    }

    public void reject() {
        if (status != RegistrationStatus.PENDING) {
            throw new IllegalStateException("Only pending registrations can be rejected.");
        }

        status = RegistrationStatus.REJECTED;
    }

    public void cancel() {
        if (status != RegistrationStatus.PENDING) {
            throw new IllegalStateException("Only pending registrations can be cancelled.");
        }

        status = RegistrationStatus.CANCELLED;
    }

    public void checkIn() {
        if (status != RegistrationStatus.CONFIRMED) {
            throw new IllegalStateException("Only confirmed registrations can be checked in.");
        }

        status = RegistrationStatus.CHECKED_IN;
    }
}