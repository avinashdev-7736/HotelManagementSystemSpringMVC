package com.hotelmanagement.controller.customer;

import com.hotelmanagement.model.entity.Booking;
import com.hotelmanagement.model.entity.Payment;
import com.hotelmanagement.service.impl.BookingServiceImpl;
import com.hotelmanagement.service.impl.PaymentServiceImpl;
import com.hotelmanagement.service.interfaces.BookingService;
import com.hotelmanagement.service.interfaces.PaymentService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class PaymentController {

    private final PaymentService paymentService;
    private final BookingService bookingService;

    public PaymentController() {
        paymentService = new PaymentServiceImpl();
        bookingService = new BookingServiceImpl();
    }

    @GetMapping("/customer/payment")
    public String showPaymentPage(
            @RequestParam(value = "bookingId", required = false)
            String bookingId,
            Model model) {

        if (bookingId == null || bookingId.trim().isEmpty()) {
            throw new IllegalArgumentException("Booking ID is required");
        }

        Long bookingIdLong = Long.parseLong(bookingId);
        Booking booking = bookingService.getBookingById(bookingIdLong);
        Payment payment = paymentService.getOrCreatePaymentForBooking(booking);
        model.addAttribute("booking", booking);
        model.addAttribute("payment", payment);
        return "customer/payment";
    }

    @PostMapping("/customer/payment")
    public String processPayment(
            @RequestParam("bookingId")
            String bookingId) {

        if (bookingId == null || bookingId.trim().isEmpty()) {
            throw new IllegalArgumentException("Booking ID is required");
        }

        Long bookingIdLong = Long.parseLong(bookingId);
        Booking booking = bookingService.getBookingById(bookingIdLong);
        Payment payment = paymentService.getOrCreatePaymentForBooking(booking);
        paymentService.processPayment(payment);
        return "redirect:/customer/my-bookings";
    }
}