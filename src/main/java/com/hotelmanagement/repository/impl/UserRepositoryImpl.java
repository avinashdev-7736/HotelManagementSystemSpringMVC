package com.hotelmanagement.repository.impl;

import com.hotelmanagement.config.HibernateUtil;
import com.hotelmanagement.model.entity.User;
import com.hotelmanagement.repository.interfaces.UserRepository;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import java.util.List;
import java.util.Optional;

public class UserRepositoryImpl
        implements UserRepository {

    private final SessionFactory sessionFactory;

    public UserRepositoryImpl() {
        this.sessionFactory =
                HibernateUtil.getSessionFactory();
    }

    @Override
    public User save(User user) {

        Transaction transaction = null;

        try (Session session =
                     sessionFactory.openSession()) {

            transaction = session.beginTransaction();

            session.persist(user);

            transaction.commit();

            return user;

        } catch (Exception e) {

            if (transaction != null) {
                transaction.rollback();
            }

            throw new RuntimeException(
                    "Failed to save user",
                    e
            );
        }
    }

    @Override
    public Optional<User> findById(Long userId) {

        try (Session session =
                     sessionFactory.openSession()) {

            User user =
                    session.get(
                            User.class,
                            userId
                    );

            return Optional.ofNullable(user);
        }
    }

    @Override
    public Optional<User> findByUsername(
            String username) {

        try (Session session =
                     sessionFactory.openSession()) {

            User user =
                    session.createQuery(
                                    """
                                    FROM User
                                    WHERE username = :username
                                    """,
                                    User.class
                            )
                            .setParameter(
                                    "username",
                                    username
                            )
                            .uniqueResult();

            return Optional.ofNullable(user);
        }
    }

    @Override
    public List<User> findAll() {

        try (Session session =
                     sessionFactory.openSession()) {

            return session.createQuery(
                            "FROM User",
                            User.class
                    )
                    .list();
        }
    }

    @Override
    public void update(User user) {

        Transaction transaction = null;

        try (Session session =
                     sessionFactory.openSession()) {

            transaction = session.beginTransaction();

            session.merge(user);

            transaction.commit();

        } catch (Exception e) {

            if (transaction != null) {
                transaction.rollback();
            }

            throw new RuntimeException(
                    "Failed to update user",
                    e
            );
        }
    }

    @Override
    public void delete(Long userId) {

        Transaction transaction = null;

        try (Session session =
                     sessionFactory.openSession()) {

            transaction = session.beginTransaction();

            User user =
                    session.get(
                            User.class,
                            userId
                    );

            if (user != null) {
                session.remove(user);
            }

            transaction.commit();

        } catch (Exception e) {

            if (transaction != null) {
                transaction.rollback();
            }

            throw new RuntimeException(
                    "Failed to delete user",
                    e
            );
        }
    }
}