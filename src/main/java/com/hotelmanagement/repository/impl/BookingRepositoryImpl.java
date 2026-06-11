package com.hotelmanagement.repository.impl;

import com.hotelmanagement.config.HibernateUtil;
import com.hotelmanagement.model.entity.Booking;
import com.hotelmanagement.model.enums.BookingStatus;
import com.hotelmanagement.repository.interfaces.BookingRepository;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import java.util.List;
import java.util.Optional;

public class BookingRepositoryImpl
        implements BookingRepository {

    private final SessionFactory sessionFactory;

    public BookingRepositoryImpl() {
        this.sessionFactory =
                HibernateUtil.getSessionFactory();
    }

    @Override
    public Booking save(Booking booking) {

        Transaction transaction = null;

        try(Session session =
                    sessionFactory.openSession()) {

            transaction =
                    session.beginTransaction();

            session.persist(booking);

            transaction.commit();

            return booking;

        } catch (Exception e) {

            if(transaction != null) {
                transaction.rollback();
            }

            throw new RuntimeException(
                    "Failed to save booking",
                    e
            );
        }
    }

    @Override
    public Optional<Booking> findById(
            Long bookingId) {

        try(Session session =
                    sessionFactory.openSession()) {

            return Optional.ofNullable(
                    session.get(
                            Booking.class,
                            bookingId
                    )
            );
        }
    }

    @Override
    public List<Booking> findAll() {

        try(Session session =
                    sessionFactory.openSession()) {

            return session.createQuery(
                            "FROM Booking",
                            Booking.class
                    )
                    .list();
        }
    }

    @Override
    public List<Booking> findByCustomerId(
            Long customerId) {

        try(Session session =
                    sessionFactory.openSession()) {

            return session.createQuery(
                            """
                            FROM Booking
                            WHERE customer.customerId
                            = :customerId
                            """,
                            Booking.class
                    )
                    .setParameter(
                            "customerId",
                            customerId
                    )
                    .list();
        }
    }

    @Override
    public List<Booking> findByRoomId(
            Long roomId) {

        try(Session session =
                    sessionFactory.openSession()) {

            return session.createQuery(
                            """
                            FROM Booking
                            WHERE room.roomId
                            = :roomId
                            """,
                            Booking.class
                    )
                    .setParameter(
                            "roomId",
                            roomId
                    )
                    .list();
        }
    }

    @Override
    public List<Booking> findByStatus(
            BookingStatus bookingStatus) {

        try(Session session =
                    sessionFactory.openSession()) {

            return session.createQuery(
                            """
                            FROM Booking
                            WHERE bookingStatus
                            = :bookingStatus
                            """,
                            Booking.class
                    )
                    .setParameter(
                            "bookingStatus",
                            bookingStatus
                    )
                    .list();
        }
    }

    @Override
    public void update(
            Booking booking) {

        Transaction transaction = null;

        try(Session session =
                    sessionFactory.openSession()) {

            transaction =
                    session.beginTransaction();

            session.merge(booking);

            transaction.commit();

        } catch (Exception e) {

            if(transaction != null) {
                transaction.rollback();
            }

            throw new RuntimeException(
                    "Failed to update booking",
                    e
            );
        }
    }

    @Override
    public void delete(
            Long bookingId) {

        Transaction transaction = null;

        try(Session session =
                    sessionFactory.openSession()) {

            transaction =
                    session.beginTransaction();

            Booking booking =
                    session.get(
                            Booking.class,
                            bookingId
                    );

            if(booking != null) {
                session.remove(booking);
            }

            transaction.commit();

        } catch (Exception e) {

            if(transaction != null) {
                transaction.rollback();
            }

            throw new RuntimeException(
                    "Failed to delete booking",
                    e
            );
        }
    }
}