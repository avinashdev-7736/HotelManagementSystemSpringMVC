package com.hotelmanagement.repository.impl;

import com.hotelmanagement.config.HibernateUtil;
import com.hotelmanagement.model.entity.Customer;
import com.hotelmanagement.repository.interfaces.CustomerRepository;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import java.util.List;
import java.util.Optional;

public class CustomerRepositoryImpl
        implements CustomerRepository {

    private final SessionFactory sessionFactory;

    public CustomerRepositoryImpl() {
        this.sessionFactory =
                HibernateUtil.getSessionFactory();
    }

    @Override
    public Customer save(Customer customer) {

        Transaction transaction = null;

        try (Session session =
                     sessionFactory.openSession()) {

            transaction = session.beginTransaction();

            session.persist(customer);

            transaction.commit();

            return customer;
        }
        catch (Exception e) {

            if(transaction != null) {
                transaction.rollback();
            }

            throw new RuntimeException(e);
        }
    }

    @Override
    public Optional<Customer> findById(Long customerId) {

        try(Session session =
                    sessionFactory.openSession()) {

            return Optional.ofNullable(
                    session.get(
                            Customer.class,
                            customerId
                    )
            );
        }
    }

    @Override
    public Customer findByUserId(Long userId) {

        try(Session session =
                    HibernateUtil
                            .getSessionFactory()
                            .openSession()) {

            return session.createQuery(
                            "FROM Customer c WHERE c.user.userId = :userId",
                            Customer.class
                    )
                    .setParameter(
                            "userId",
                            userId
                    )
                    .uniqueResult();
        }
    }

    @Override
    public Optional<Customer> findByEmail(
            String email) {

        try(Session session =
                    sessionFactory.openSession()) {

            Customer customer =
                    session.createQuery(
                                    """
                                    FROM Customer
                                    WHERE email = :email
                                    """,
                                    Customer.class
                            )
                            .setParameter(
                                    "email",
                                    email
                            )
                            .uniqueResult();

            return Optional.ofNullable(customer);
        }
    }

    @Override
    public List<Customer> findAll() {

        try(Session session =
                    sessionFactory.openSession()) {

            return session.createQuery(
                            "FROM Customer",
                            Customer.class
                    )
                    .list();
        }
    }

    @Override
    public void update(Customer customer) {

        Transaction transaction = null;

        try(Session session =
                    sessionFactory.openSession()) {

            transaction =
                    session.beginTransaction();

            session.merge(customer);

            transaction.commit();
        }
        catch (Exception e) {

            if(transaction != null) {
                transaction.rollback();
            }

            throw new RuntimeException(e);
        }
    }

    @Override
    public void delete(Long customerId) {

        Transaction transaction = null;

        try(Session session =
                    sessionFactory.openSession()) {

            transaction =
                    session.beginTransaction();

            Customer customer =
                    session.get(
                            Customer.class,
                            customerId
                    );

            if(customer != null) {
                session.remove(customer);
            }

            transaction.commit();
        }
        catch (Exception e) {

            if(transaction != null) {
                transaction.rollback();
            }

            throw new RuntimeException(e);
        }
    }
}