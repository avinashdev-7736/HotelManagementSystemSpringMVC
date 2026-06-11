package com.hotelmanagement.controller.customer;

import com.hotelmanagement.model.entity.Booking;
import com.hotelmanagement.model.entity.Customer;
import com.hotelmanagement.model.entity.Room;
import com.hotelmanagement.model.entity.User;
import com.hotelmanagement.model.enums.RoomStatus;
import com.hotelmanagement.service.impl.BookingServiceImpl;
import com.hotelmanagement.service.impl.CustomerServiceImpl;
import com.hotelmanagement.service.impl.RoomServiceImpl;
import com.hotelmanagement.service.interfaces.BookingService;
import com.hotelmanagement.service.interfaces.CustomerService;
import com.hotelmanagement.service.interfaces.RoomService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;

@Controller
public class BookingController {

    private final BookingService bookingService;
    private final RoomService roomService;
    private final CustomerService customerService;

    public BookingController() {
        bookingService = new BookingServiceImpl();
        roomService = new RoomServiceImpl();
        customerService = new CustomerServiceImpl();
    }

    @GetMapping("/customer/booking")
    public String showBookingPage(Model model) {
        model.addAttribute("rooms", roomService.getRoomsByStatus(RoomStatus.AVAILABLE));
        return "customer/booking";
    }

    @PostMapping("/customer/booking")
    public String createBooking(
            @RequestParam("roomId") Long roomId,
            @RequestParam("checkInDate") LocalDate checkInDate,
            @RequestParam("checkOutDate") LocalDate checkOutDate,
            HttpServletRequest request) {

        System.out.println("ROOM PARAM = " + roomId);
        if (checkInDate.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("Check-in date cannot be in the past");
        }

        if (!checkOutDate.isAfter(checkInDate)) {
            throw new IllegalArgumentException("Check-out date must be after check-in date");
        }

        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("loggedInUser");

        Customer customer = customerService.getCustomerByUserId(user.getUserId());
        Room room = roomService.getRoomById(roomId);

        Booking booking = new Booking();
        booking.setCustomer(customer);
        booking.setRoom(room);
        booking.setCheckInDate(checkInDate);
        booking.setCheckOutDate(checkOutDate);

        bookingService.createBooking(booking);

        return "redirect:/customer/my-bookings";
    }
}