package com.hotelmanagement.service.impl;

import com.hotelmanagement.exception.BookingNotFoundException;
import com.hotelmanagement.exception.BusinessException;
import com.hotelmanagement.exception.RoomUnavailableException;
import com.hotelmanagement.model.entity.Booking;
import com.hotelmanagement.model.entity.Room;
import com.hotelmanagement.model.enums.BookingStatus;
import com.hotelmanagement.model.enums.RoomStatus;
import com.hotelmanagement.config.HibernateUtil;
import com.hotelmanagement.repository.impl.BookingRepositoryImpl;
import com.hotelmanagement.repository.impl.RoomRepositoryImpl;
import com.hotelmanagement.service.interfaces.PaymentService;
import org.hibernate.LockMode;
import org.hibernate.Session;
import org.hibernate.Transaction;
import com.hotelmanagement.repository.interfaces.BookingRepository;
import com.hotelmanagement.repository.interfaces.RoomRepository;
import com.hotelmanagement.service.interfaces.BookingService;

import java.time.LocalDate;
import java.util.List;

public class BookingServiceImpl
        implements BookingService {

    private final BookingRepository bookingRepository;

    private final RoomRepository roomRepository;

    private final PaymentService paymentService;

    public BookingServiceImpl() {

        this.bookingRepository =
                new BookingRepositoryImpl();

        this.roomRepository =
                new RoomRepositoryImpl();

        this.paymentService =
                new PaymentServiceImpl();
    }

    @Override
    public Booking createBooking(
            Booking booking) {

        validateBooking(booking);

        Transaction transaction = null;

        // Use a single Hibernate session and a pessimistic write lock on the Room
        // to prevent concurrent bookings from reading AVAILABLE at the same time.
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            transaction = session.beginTransaction();

            Long roomId = booking.getRoom().getRoomId();

            // Acquire a pessimistic write lock on the room row
            Room room = session.get(
                    Room.class,
                    roomId,
                    LockMode.PESSIMISTIC_WRITE
            );

            if (room == null) {

                throw new RoomUnavailableException("Room not found");
            }

            if (room.getRoomStatus() != RoomStatus.AVAILABLE) {

                throw new RoomUnavailableException("Room is not available");
            }

            booking.setBookingStatus(BookingStatus.CONFIRMED);

            // ensure booking references the managed Room entity
            booking.setRoom(room);

            room.setRoomStatus(RoomStatus.OCCUPIED);

            // Persist booking and flush updates in the same transaction
            session.persist(booking);

            // Room is a managed entity after get(), so its state will be updated on commit

            transaction.commit();

            return booking;

        } catch (RuntimeException e) {

            if (transaction != null) {
                try {
                    transaction.rollback();
                } catch (Exception ex) {
                    // ignore
                }
            }

            throw e;
        } catch (Exception e) {

            if (transaction != null) {
                try {
                    transaction.rollback();
                } catch (Exception ex) {
                    // ignore
                }
            }

            throw new RuntimeException("Failed to create booking", e);
        } finally {

            // After successful booking creation, auto-create PENDING payment
            if (booking.getBookingId() != null) {
                try {

                    paymentService
                            .createPaymentForBooking(
                                    booking
                            );

                } catch (Exception e) {

                    System.err.println(
                            "Warning: Failed to auto-create payment for booking "
                                    + booking.getBookingId()
                                    + ": " + e.getMessage()
                    );
                    // Don't fail the booking if payment creation fails
                }
            }
        }
    }

    @Override
    public Booking getBookingById(
            Long bookingId) {

        return bookingRepository.findById(
                        bookingId
                )
                .orElseThrow(
                        () -> new BookingNotFoundException(
                                "Booking not found : "
                                        + bookingId
                        )
                );
    }

    @Override
    public List<Booking> getAllBookings() {

        return bookingRepository.findAll();
    }

    @Override
    public List<Booking> getBookingsByCustomer(
            Long customerId) {

        return bookingRepository
                .findByCustomerId(customerId);
    }

    @Override
    public List<Booking> getBookingsByRoom(
            Long roomId) {

        return bookingRepository
                .findByRoomId(roomId);
    }

    @Override
    public List<Booking> getBookingsByStatus(
            BookingStatus bookingStatus) {

        return bookingRepository
                .findByStatus(bookingStatus);
    }

    @Override
    public void cancelBooking(
            Long bookingId) {

        Booking booking =
                getBookingById(bookingId);

        booking.setBookingStatus(
                BookingStatus.CANCELLED
        );

        Room room =
                booking.getRoom();

        room.setRoomStatus(
                RoomStatus.AVAILABLE
        );

        roomRepository.update(room);

        bookingRepository.update(
                booking
        );
    }

    @Override
    public void completeBooking(
            Long bookingId) {

        Booking booking =
                getBookingById(bookingId);

        booking.setBookingStatus(
                BookingStatus.COMPLETED
        );

        Room room =
                booking.getRoom();

        room.setRoomStatus(
                RoomStatus.AVAILABLE
        );

        roomRepository.update(room);

        bookingRepository.update(
                booking
        );
    }

    @Override
    public void updateBooking(
            Booking booking) {

        validateBooking(booking);

        bookingRepository.update(
                booking
        );
    }

    private void validateBooking(
            Booking booking) {

        if(booking == null) {

            throw new BusinessException(
                    "Booking cannot be null"
            );
        }

        if(booking.getCustomer() == null) {

            throw new BusinessException(
                    "Customer is required"
            );
        }

        if(booking.getRoom() == null) {

            throw new BusinessException(
                    "Room is required"
            );
        }

        LocalDate checkIn =
                booking.getCheckInDate();

        LocalDate checkOut =
                booking.getCheckOutDate();

        if(checkIn == null
                || checkOut == null) {

            throw new BusinessException(
                    "Booking dates are required"
            );
        }

        if(checkOut.isBefore(checkIn)
                || checkOut.equals(checkIn)) {

            throw new BusinessException(
                    "Invalid booking dates"
            );
        }
    }
}