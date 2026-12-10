package com.esports.tournamentmanager.repository;

import com.esports.tournamentmanager.model.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface PaymentRepository extends JpaRepository<Payment, Long> {

    @Query("""
            select p from Payment p
            join fetch p.registration r
            join fetch r.team
            join fetch r.tournament
            """)
    List<Payment> findAllWithRegistrationDetails();
}