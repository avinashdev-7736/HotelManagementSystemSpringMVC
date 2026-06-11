package com.hotelmanagement.model.entity;

import com.hotelmanagement.model.enums.BookingStatus;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.math.BigDecimal;
import java.time.temporal.ChronoUnit;

@Entity
@Table(name = "bookings")
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long bookingId;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(
            name = "customer_id",
            nullable = false
    )
    private Customer customer;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(
            name = "room_id",
            nullable = false
    )
    private Room room;

    @Column(nullable = false)
    private LocalDate checkInDate;

    @Column(nullable = false)
    private LocalDate checkOutDate;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private BookingStatus bookingStatus;

    public Booking() {
    }

    public Booking(Customer customer,
                   Room room,
                   LocalDate checkInDate,
                   LocalDate checkOutDate,
                   BookingStatus bookingStatus) {
        this.customer = customer;
        this.room = room;
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
        this.bookingStatus = bookingStatus;
    }

    public Long getBookingId() {
        return bookingId;
    }

    public void setBookingId(Long bookingId) {
        this.bookingId = bookingId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public Room getRoom() {
        return room;
    }

    public void setRoom(Room room) {
        this.room = room;
    }

    public LocalDate getCheckInDate() {
        return checkInDate;
    }

    public void setCheckInDate(LocalDate checkInDate) {
        this.checkInDate = checkInDate;
    }

    public LocalDate getCheckOutDate() {
        return checkOutDate;
    }

    public void setCheckOutDate(LocalDate checkOutDate) {
        this.checkOutDate = checkOutDate;
    }

    public BookingStatus getBookingStatus() {
        return bookingStatus;
    }

    public void setBookingStatus(BookingStatus bookingStatus) {
        this.bookingStatus = bookingStatus;
    }

    @Override
    public String toString() {
        return "Booking{" +
                "bookingId=" + bookingId +
                ", customer=" + customer +
                ", room=" + room +
                ", checkInDate=" + checkInDate +
                ", checkOutDate=" + checkOutDate +
                ", bookingStatus=" + bookingStatus +
                '}';
    }

    /**
     * Calculate the total payment amount for this booking.
     * Amount = room price × number of nights
     */
    public BigDecimal calculateTotalAmount() {

        if (room == null || room.getPrice() == null
                || checkInDate == null || checkOutDate == null) {

            return BigDecimal.ZERO;
        }

        long numberOfNights = ChronoUnit.DAYS.between(
                checkInDate,
                checkOutDate
        );

        if (numberOfNights <= 0) {
            return BigDecimal.ZERO;
        }

        return room.getPrice()
                .multiply(BigDecimal.valueOf(numberOfNights));
    }
}