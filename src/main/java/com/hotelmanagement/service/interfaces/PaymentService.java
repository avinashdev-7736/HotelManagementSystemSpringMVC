package com.hotelmanagement.service.interfaces;

import com.hotelmanagement.model.entity.Payment;
import com.hotelmanagement.model.entity.Booking;
import com.hotelmanagement.model.enums.PaymentStatus;

import java.util.List;

public interface PaymentService {

    Payment processPayment(Payment payment);

    Payment getPaymentById(Long paymentId);

    Payment getPaymentByBookingId(Long bookingId);

    List<Payment> getAllPayments();

    List<Payment> getPaymentsByStatus(
            PaymentStatus paymentStatus);

    List<Payment> getPaymentsByCustomerId(
            Long customerId);

    void updatePayment(Payment payment);

    void markPaymentFailed(Long paymentId);

    Payment createPaymentForBooking(
            Booking booking);

    Payment getOrCreatePaymentForBooking(
            Booking booking);
}