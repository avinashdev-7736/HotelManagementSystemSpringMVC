package com.hotelmanagement.service.impl;

import com.hotelmanagement.exception.BusinessException;
import com.hotelmanagement.exception.PaymentNotFoundException;
import com.hotelmanagement.model.entity.Booking;
import com.hotelmanagement.util.ValidationUtil;
import com.hotelmanagement.model.entity.Payment;
import java.util.Optional;
import com.hotelmanagement.model.enums.BookingStatus;
import com.hotelmanagement.model.enums.PaymentStatus;
import com.hotelmanagement.repository.impl.BookingRepositoryImpl;
import com.hotelmanagement.repository.impl.PaymentRepositoryImpl;
import com.hotelmanagement.repository.interfaces.BookingRepository;
import com.hotelmanagement.repository.interfaces.PaymentRepository;
import com.hotelmanagement.service.interfaces.PaymentService;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public class PaymentServiceImpl
        implements PaymentService {

    private final PaymentRepository paymentRepository;

    private final BookingRepository bookingRepository;

    public PaymentServiceImpl() {

        this.paymentRepository =
                new PaymentRepositoryImpl();

        this.bookingRepository =
                new BookingRepositoryImpl();
    }

    @Override
    public Payment processPayment(
            Payment payment) {

        validatePayment(payment);

        // Ensure payment amount matches the booking total
        Booking booking = payment.getBooking();
        BigDecimal requiredAmount = booking.calculateTotalAmount();

        if (!ValidationUtil.isExactPaymentAmount(
                requiredAmount,
                payment.getAmount())) {

            throw new BusinessException(
                    "Payment amount must be exactly "
                    + requiredAmount
                    + ". Provided: "
                    + payment.getAmount()
            );
        }

        // Prevent re-processing an already paid payment
        if (payment.getPaymentStatus() == PaymentStatus.PAID) {
            throw new BusinessException("Payment has already been completed");
        }

        payment.setPaymentDate(
                LocalDateTime.now()
        );

        payment.setPaymentStatus(
                PaymentStatus.PAID
        );


        booking.setBookingStatus(
                BookingStatus.COMPLETED
        );

        bookingRepository.update(
                booking
        );

        // If payment already exists (has id), update it; otherwise save new
        if (payment.getPaymentId() == null) {
            return paymentRepository.save(payment);
        } else {
            paymentRepository.update(payment);
            return payment;
        }
    }

    @Override
    public Payment getPaymentById(
            Long paymentId) {

        return paymentRepository.findById(
                        paymentId
                )
                .orElseThrow(
                        () -> new PaymentNotFoundException(
                                "Payment not found : "
                                        + paymentId
                        )
                );
    }

    @Override
    public Payment getPaymentByBookingId(
            Long bookingId) {

        return paymentRepository
                .findByBookingId(
                        bookingId
                )
                .orElseThrow(
                        () -> new PaymentNotFoundException(
                                "Payment not found for booking : "
                                        + bookingId
                        )
                );
    }

    @Override
    public List<Payment> getAllPayments() {

        return paymentRepository.findAll();
    }

    @Override
    public List<Payment> getPaymentsByStatus(
            PaymentStatus paymentStatus) {

        return paymentRepository
                .findByStatus(paymentStatus);
    }

    @Override
    public void updatePayment(
            Payment payment) {

        validatePayment(payment);

        paymentRepository.update(
                payment
        );
    }

    @Override
    public void markPaymentFailed(
            Long paymentId) {

        Payment payment =
                getPaymentById(paymentId);

        payment.setPaymentStatus(
                PaymentStatus.FAILED
        );

        paymentRepository.update(
                payment
        );
    }

    private void validatePayment(
            Payment payment) {

        if(payment == null) {

            throw new BusinessException(
                    "Payment cannot be null"
            );
        }

        if(payment.getBooking() == null) {

            throw new BusinessException(
                    "Booking is required"
            );
        }

        if(payment.getAmount() == null
                || payment.getAmount()
                .compareTo(BigDecimal.ZERO)
                <= 0) {

            throw new BusinessException(
                    "Amount must be greater than zero"
            );
        }
    }

    @Override
    public Payment createPaymentForBooking(
            Booking booking) {

        if (booking == null) {
            throw new BusinessException(
                    "Booking cannot be null"
            );
        }

        BigDecimal calculatedAmount =
                booking.calculateTotalAmount();

        if (calculatedAmount.compareTo(
                BigDecimal.ZERO) <= 0) {

            throw new BusinessException(
                    "Unable to calculate payment amount"
            );
        }

        Payment payment = new Payment();

        payment.setBooking(booking);

        payment.setAmount(calculatedAmount);

        payment.setPaymentDate(
                LocalDateTime.now()
        );

        payment.setPaymentStatus(
                PaymentStatus.PENDING
        );

        return paymentRepository.save(payment);
    }

    @Override
    public Payment getOrCreatePaymentForBooking(
            Booking booking) {

        Optional<Payment> existingPayment =
                paymentRepository.findByBookingId(
                        booking.getBookingId()
                );

        if (existingPayment.isPresent()) {

            return existingPayment.get();
        }

        return createPaymentForBooking(booking);
    }

    @Override
    public List<Payment> getPaymentsByCustomerId(
            Long customerId) {

        return paymentRepository.findAll()
                .stream()
                .filter(payment ->
                        payment.getBooking()
                                .getCustomer()
                                .getCustomerId()
                                .equals(customerId))
                .toList();
    }
}