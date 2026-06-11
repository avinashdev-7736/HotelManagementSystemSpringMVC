package com.hotelmanagement.controller.receptionist;

import com.hotelmanagement.model.entity.Booking;
import com.hotelmanagement.model.enums.BookingStatus;
import com.hotelmanagement.service.impl.BookingServiceImpl;
import com.hotelmanagement.service.interfaces.BookingService;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class CheckInController {

    private final BookingService bookingService;

    public CheckInController() {
        bookingService = new BookingServiceImpl();
    }

    @GetMapping("/receptionist/check-in")
    public String showCheckInPage() {
        return "receptionist/check-in";
    }

    @PostMapping("/receptionist/check-in")
    public String checkIn(
            @RequestParam("bookingId") Long bookingId) {

        Booking booking = bookingService.getBookingById(bookingId);
        booking.setBookingStatus(BookingStatus.CHECKED_IN);
        bookingService.updateBooking(booking);
        return "redirect:/receptionist/dashboard";
    }
}