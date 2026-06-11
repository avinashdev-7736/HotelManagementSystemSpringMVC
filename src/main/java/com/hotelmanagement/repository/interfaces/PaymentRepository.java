package com.hotelmanagement.repository.interfaces;

import com.hotelmanagement.model.entity.Payment;
import com.hotelmanagement.model.enums.PaymentStatus;

import java.util.List;
import java.util.Optional;

public interface PaymentRepository {

    Payment save(Payment payment);

    Optional<Payment> findById(Long paymentId);

    Optional<Payment> findByBookingId(Long bookingId);

    List<Payment> findAll();

    List<Payment> findByStatus(
            PaymentStatus paymentStatus);

    void update(Payment payment);

    void delete(Long paymentId);
}