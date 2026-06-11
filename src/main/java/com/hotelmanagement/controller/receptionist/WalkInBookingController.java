package com.hotelmanagement.controller.receptionist;

import com.hotelmanagement.model.entity.Booking;
import com.hotelmanagement.model.entity.Customer;
import com.hotelmanagement.model.entity.Room;
import com.hotelmanagement.service.impl.BookingServiceImpl;
import com.hotelmanagement.service.impl.CustomerServiceImpl;
import com.hotelmanagement.service.impl.RoomServiceImpl;
import com.hotelmanagement.service.interfaces.BookingService;
import com.hotelmanagement.service.interfaces.CustomerService;
import com.hotelmanagement.service.interfaces.RoomService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;

@Controller
public class WalkInBookingController {

    private final BookingService bookingService;
    private final CustomerService customerService;
    private final RoomService roomService;

    public WalkInBookingController() {
        bookingService = new BookingServiceImpl();
        customerService = new CustomerServiceImpl();
        roomService = new RoomServiceImpl();
    }

    @GetMapping("/receptionist/walk-in-booking")
    public String showWalkInBookingPage(Model model) {
        model.addAttribute("customers", customerService.getAllCustomers());
        model.addAttribute("rooms", roomService.getAllRooms());
        return "receptionist/walk-in-booking";
    }

    @PostMapping("/receptionist/walk-in-booking")
    public String createWalkInBooking(
            @RequestParam("customerId") Long customerId,
            @RequestParam("roomId") Long roomId,
            @RequestParam("checkinDate") LocalDate checkInDate,
            @RequestParam("checkOutDate") LocalDate checkOutDate) {

        Customer customer = customerService.getCustomerById(customerId);
        Room room = roomService.getRoomById(roomId);
        Booking booking = new Booking();
        booking.setCustomer(customer);
        booking.setRoom(room);
        booking.setCheckInDate(checkInDate);
        booking.setCheckOutDate(checkOutDate);
        bookingService.createBooking(booking);

        return "redirect:/receptionist/dashboard";
    }
}