package com.hotelmanagement.service.impl;

import com.hotelmanagement.model.entity.Booking;
import com.hotelmanagement.model.entity.Payment;
import com.hotelmanagement.model.entity.Room;
import com.hotelmanagement.model.enums.RoomStatus;
import com.hotelmanagement.repository.impl.BookingRepositoryImpl;
import com.hotelmanagement.repository.impl.PaymentRepositoryImpl;
import com.hotelmanagement.repository.impl.RoomRepositoryImpl;
import com.hotelmanagement.repository.interfaces.BookingRepository;
import com.hotelmanagement.repository.interfaces.PaymentRepository;
import com.hotelmanagement.repository.interfaces.RoomRepository;
import com.hotelmanagement.service.interfaces.ReportService;

import java.math.BigDecimal;
import java.util.List;

public class ReportServiceImpl
        implements ReportService {


    private final BookingRepository bookingRepository;
    private final PaymentRepository paymentRepository;
    private final RoomRepository roomRepository;

    public ReportServiceImpl() {

        bookingRepository =
                new BookingRepositoryImpl();

        paymentRepository =
                new PaymentRepositoryImpl();

        roomRepository =
                new RoomRepositoryImpl();
    }

    @Override
    public List<Booking> generateBookingReport() {
        return bookingRepository.findAll();
    }

    @Override
    public List<Payment> generatePaymentReport() {
        return paymentRepository.findAll();
    }

    @Override
    public List<Room> generateRoomReport() {
        return roomRepository.findAll();
    }

    @Override
    public long getTotalBookings() {
        return bookingRepository.findAll().size();
    }

    @Override
    public long getTotalPayments() {
        return paymentRepository.findAll().size();
    }

    @Override
    public long getTotalRooms() {
        return roomRepository.findAll().size();
    }

    @Override
    public long getAvailableRooms() {

        return roomRepository.findAll()
                .stream()
                .filter(room ->
                        room.getRoomStatus()
                                == RoomStatus.AVAILABLE)
                .count();
    }

    @Override
    public long getOccupiedRooms() {

        return roomRepository.findAll()
                .stream()
                .filter(room ->
                        room.getRoomStatus()
                                != RoomStatus.AVAILABLE)
                .count();
    }

    @Override
    public BigDecimal getTotalRevenue() {

        return paymentRepository.findAll()
                .stream()
                .map(Payment::getAmount)
                .reduce(
                        BigDecimal.ZERO,
                        BigDecimal::add
                );
    }


}
