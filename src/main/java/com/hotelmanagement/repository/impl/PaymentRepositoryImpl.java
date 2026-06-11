package com.hotelmanagement.repository.impl;

import com.hotelmanagement.config.HibernateUtil;
import com.hotelmanagement.model.entity.Payment;
import com.hotelmanagement.model.enums.PaymentStatus;
import com.hotelmanagement.repository.interfaces.PaymentRepository;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import java.util.List;
import java.util.Optional;

public class PaymentRepositoryImpl
        implements PaymentRepository {

    private final SessionFactory sessionFactory;

    public PaymentRepositoryImpl() {
        this.sessionFactory =
                HibernateUtil.getSessionFactory();
    }

    @Override
    public Payment save(Payment payment) {

        Transaction transaction = null;

        try (Session session =
                     sessionFactory.openSession()) {

            transaction =
                    session.beginTransaction();

            session.persist(payment);

            transaction.commit();

            return payment;

        } catch (Exception e) {

            if (transaction != null) {
                transaction.rollback();
            }

            throw new RuntimeException(
                    "Failed to save payment",
                    e
            );
        }
    }

    @Override
    public Optional<Payment> findById(
            Long paymentId) {

        try (Session session =
                     sessionFactory.openSession()) {

            return Optional.ofNullable(
                    session.get(
                            Payment.class,
                            paymentId
                    )
            );
        }
    }

    @Override
    public Optional<Payment> findByBookingId(
            Long bookingId) {

        try (Session session =
                     sessionFactory.openSession()) {

            Payment payment =
                    session.createQuery(
                                    """
                                    FROM Payment
                                    WHERE booking.bookingId
                                    = :bookingId
                                    """,
                                    Payment.class
                            )
                            .setParameter(
                                    "bookingId",
                                    bookingId
                            )
                            .uniqueResult();

            return Optional.ofNullable(payment);
        }
    }

    @Override
    public List<Payment> findAll() {

        try (Session session =
                     sessionFactory.openSession()) {

            return session.createQuery(
                            "FROM Payment",
                            Payment.class
                    )
                    .list();
        }
    }

    @Override
    public List<Payment> findByStatus(
            PaymentStatus paymentStatus) {

        try (Session session =
                     sessionFactory.openSession()) {

            return session.createQuery(
                            """
                            FROM Payment
                            WHERE paymentStatus
                            = :paymentStatus
                            """,
                            Payment.class
                    )
                    .setParameter(
                            "paymentStatus",
                            paymentStatus
                    )
                    .list();
        }
    }

    @Override
    public void update(
            Payment payment) {

        Transaction transaction = null;

        try (Session session =
                     sessionFactory.openSession()) {

            transaction =
                    session.beginTransaction();

            session.merge(payment);

            transaction.commit();

        } catch (Exception e) {

            if (transaction != null) {
                transaction.rollback();
            }

            throw new RuntimeException(
                    "Failed to update payment",
                    e
            );
        }
    }

    @Override
    public void delete(
            Long paymentId) {

        Transaction transaction = null;

        try (Session session =
                     sessionFactory.openSession()) {

            transaction =
                    session.beginTransaction();

            Payment payment =
                    session.get(
                            Payment.class,
                            paymentId
                    );

            if (payment != null) {
                session.remove(payment);
            }

            transaction.commit();

        } catch (Exception e) {

            if (transaction != null) {
                transaction.rollback();
            }

            throw new RuntimeException(
                    "Failed to delete payment",
                    e
            );
        }
    }
}