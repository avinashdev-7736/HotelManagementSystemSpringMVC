package com.hotelmanagement.service.interfaces;

import com.hotelmanagement.model.entity.Booking;
import com.hotelmanagement.model.enums.BookingStatus;

import java.util.List;

public interface BookingService {

    Booking createBooking(Booking booking);

    Booking getBookingById(Long bookingId);

    List<Booking> getAllBookings();

    List<Booking> getBookingsByCustomer(
            Long customerId);

    List<Booking> getBookingsByRoom(
            Long roomId);

    List<Booking> getBookingsByStatus(
            BookingStatus bookingStatus);

    void cancelBooking(Long bookingId);

    void completeBooking(Long bookingId);

    void updateBooking(Booking booking);
}