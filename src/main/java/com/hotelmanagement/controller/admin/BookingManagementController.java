package com.hotelmanagement.controller.admin;

import com.hotelmanagement.service.impl.BookingServiceImpl;
import com.hotelmanagement.service.interfaces.BookingService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class BookingManagementController {

    private final BookingService bookingService;

    public BookingManagementController() {
        bookingService = new BookingServiceImpl();
    }

    @GetMapping("/admin/bookings")
    public String showBookings(Model model) {
        model.addAttribute("bookings", bookingService.getAllBookings());
        return "admin/bookings";
    }
}