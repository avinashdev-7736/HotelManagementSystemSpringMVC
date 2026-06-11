package com.hotelmanagement.service.interfaces;

import com.hotelmanagement.model.entity.Booking;
import com.hotelmanagement.model.entity.Payment;
import com.hotelmanagement.model.entity.Room;

import java.math.BigDecimal;
import java.util.List;

public interface ReportService {

    List<Booking> generateBookingReport();

    List<Payment> generatePaymentReport();

    List<Room> generateRoomReport();

    long getTotalBookings();

    long getTotalPayments();

    long getTotalRooms();

    long getAvailableRooms();

    long getOccupiedRooms();

    BigDecimal getTotalRevenue();
}