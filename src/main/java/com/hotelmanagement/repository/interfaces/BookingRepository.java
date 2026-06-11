package com.hotelmanagement.repository.interfaces;

import com.hotelmanagement.model.entity.Booking;
import com.hotelmanagement.model.enums.BookingStatus;

import java.util.List;
import java.util.Optional;

public interface BookingRepository {

    Booking save(Booking booking);

    Optional<Booking> findById(Long bookingId);

    List<Booking> findAll();

    List<Booking> findByCustomerId(Long customerId);

    List<Booking> findByRoomId(Long roomId);

    List<Booking> findByStatus(
            BookingStatus bookingStatus);

    void update(Booking booking);

    void delete(Long bookingId);
}