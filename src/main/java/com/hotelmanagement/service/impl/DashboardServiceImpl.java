package com.hotelmanagement.service.impl;

import com.hotelmanagement.model.dto.DashboardReportDTO;
import com.hotelmanagement.model.enums.RoomStatus;
import com.hotelmanagement.repository.impl.BookingRepositoryImpl;
import com.hotelmanagement.repository.impl.PaymentRepositoryImpl;
import com.hotelmanagement.repository.impl.RoomRepositoryImpl;
import com.hotelmanagement.repository.interfaces.BookingRepository;
import com.hotelmanagement.repository.interfaces.PaymentRepository;
import com.hotelmanagement.repository.interfaces.RoomRepository;
import com.hotelmanagement.service.interfaces.DashboardService;

public class DashboardServiceImpl
        implements DashboardService {

    private final RoomRepository roomRepository;
    private final BookingRepository bookingRepository;
    private final PaymentRepository paymentRepository;

    public DashboardServiceImpl() {

        roomRepository =
                new RoomRepositoryImpl();

        bookingRepository =
                new BookingRepositoryImpl();

        paymentRepository =
                new PaymentRepositoryImpl();
    }

    @Override
    public DashboardReportDTO getDashboardData() {

        long totalRooms =
                roomRepository.findAll().size();

        long availableRooms =
                roomRepository.findByStatus(
                        RoomStatus.AVAILABLE
                ).size();

        long occupiedRooms =
                roomRepository.findByStatus(
                        RoomStatus.OCCUPIED
                ).size();

        long totalBookings =
                bookingRepository.findAll().size();

        long totalPayments =
                paymentRepository.findAll().size();

        return new DashboardReportDTO(
                totalRooms,
                availableRooms,
                occupiedRooms,
                totalBookings,
                totalPayments
        );
    }
}