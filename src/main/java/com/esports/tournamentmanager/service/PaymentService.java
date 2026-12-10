package com.esports.tournamentmanager.service;

import com.esports.tournamentmanager.model.entity.Payment;
import com.esports.tournamentmanager.model.entity.Registration;
import com.esports.tournamentmanager.model.enums.PaymentMethod;
import com.esports.tournamentmanager.repository.PaymentRepository;
import com.esports.tournamentmanager.repository.RegistrationRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.esports.tournamentmanager.model.enums.PaymentStatus;
import java.time.LocalDate;
import java.util.List;


@Service
@RequiredArgsConstructor
public class PaymentService {

    private final PaymentRepository paymentRepository;
    private final RegistrationRepository registrationRepository;

    @Transactional
    public Payment completePayment(Long registrationId, PaymentMethod paymentMethod) {
        Registration registration = registrationRepository.findById(registrationId)
                .orElseThrow(() -> new IllegalArgumentException("Registration not found."));

        Payment payment = registration.getPayment();

        if (payment == null) {
            throw new IllegalStateException("Registration does not have an assigned payment.");
        }

        payment.setMethod(paymentMethod);
        payment.completePayment();

        return paymentRepository.save(payment);
    }
    public List<Payment> findAllPayments() {
        return paymentRepository.findAllWithRegistrationDetails();
    }

    @Transactional
    public void updateExpiredPayments() {
        List<Payment> payments = paymentRepository.findAllWithRegistrationDetails();

        for (Payment payment : payments) {
            boolean expired = LocalDate.now().isAfter(payment.getRegistration().getPaymentDeadline());

            if (payment.getStatus() == PaymentStatus.NOT_COMPLETED && expired) {
                payment.failPayment();
            }
        }

        paymentRepository.saveAll(payments);
    }

}