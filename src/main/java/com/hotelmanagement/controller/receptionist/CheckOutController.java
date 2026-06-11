package com.hotelmanagement.controller.receptionist;

import com.hotelmanagement.model.entity.Booking;
import com.hotelmanagement.model.entity.Room;
import com.hotelmanagement.model.enums.RoomStatus;
import com.hotelmanagement.service.impl.BookingServiceImpl;
import com.hotelmanagement.service.impl.RoomServiceImpl;
import com.hotelmanagement.service.interfaces.BookingService;
import com.hotelmanagement.service.interfaces.RoomService;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class CheckOutController {

    private final BookingService bookingService;
    private final RoomService roomService;

    public CheckOutController() {
        bookingService = new BookingServiceImpl();
        roomService = new RoomServiceImpl();
    }

    @GetMapping("/receptionist/check-out")
    public String showCheckOutPage() {
        return "receptionist/check-out";
    }

    @PostMapping("/receptionist/check-out")
    public String checkOut(
            @RequestParam("bookingId") Long bookingId) {

        Booking booking = bookingService.getBookingById(bookingId);
        bookingService.completeBooking(bookingId);
        Room room = booking.getRoom();
        room.setRoomStatus(RoomStatus.AVAILABLE);
        roomService.updateRoom(room);

        return "redirect:/receptionist/dashboard";
    }
}