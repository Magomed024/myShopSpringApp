package com.example.demo.repository;

import com.example.demo.entity.payment.Payment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PaymentRepository extends JpaRepository<Payment,Long> {

    Optional<Payment> findById(Long id);

    Optional<Payment> findByProviderTransactionId(String providerTransactionId);
}
