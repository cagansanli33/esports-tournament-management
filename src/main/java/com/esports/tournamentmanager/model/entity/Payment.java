package com.esports.tournamentmanager.model.entity;

import com.esports.tournamentmanager.model.enums.PaymentMethod;
import com.esports.tournamentmanager.model.enums.PaymentStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name = "payments")
@Getter
@Setter
@NoArgsConstructor
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @PositiveOrZero
    @Column(nullable = false)
    private double amount;

    @Column(nullable = true)
    private LocalDate paymentDate;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private PaymentMethod method;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private PaymentStatus status;

    public static final double latePaymentPenalty = 50.0;

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "registration_id", nullable = false, unique = true)
    private Registration registration;

    public Payment(double amount,
                   PaymentMethod method,
                   Registration registration) {

        if (registration == null) {
            throw new IllegalArgumentException("Payment must belong to a registration.");
        }

        this.amount = amount;
        this.method = method;
        this.registration = registration;
        this.status = PaymentStatus.NOT_COMPLETED;
    }

    public static double getLatePaymentPenalty() {
        return latePaymentPenalty;
    }

    public void completePayment() {
        if (status != PaymentStatus.NOT_COMPLETED) {
            throw new IllegalStateException("Only not completed payments can be completed.");
        }

        this.paymentDate = LocalDate.now();
        this.status = PaymentStatus.COMPLETED;
    }

    public void failPayment() {
        if (status == PaymentStatus.COMPLETED) {
            throw new IllegalStateException("Completed payment cannot be failed.");
        }

        this.status = PaymentStatus.FAILED;
    }

    @Transient
    public boolean isCompleted() {
        return status == PaymentStatus.COMPLETED;
    }
}