package com.hotelmanagement.controller.customer;

import com.hotelmanagement.model.entity.Customer;
import com.hotelmanagement.model.entity.User;
import com.hotelmanagement.service.impl.BookingServiceImpl;
import com.hotelmanagement.service.impl.CustomerServiceImpl;
import com.hotelmanagement.service.interfaces.BookingService;
import com.hotelmanagement.service.interfaces.CustomerService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MyBookingsController {

    private final BookingService bookingService;
    private final CustomerService customerService;

    public MyBookingsController() {
        bookingService = new BookingServiceImpl();
        customerService = new CustomerServiceImpl();
    }

    @GetMapping("/customer/my-bookings")
    public String showMyBookings(HttpServletRequest request, Model model) {
        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("loggedInUser");
        Customer customer = customerService.getCustomerByUserId(user.getUserId());
        model.addAttribute("bookings", bookingService.getBookingsByCustomer(customer.getCustomerId()));

        return "customer/my-bookings";
    }
}