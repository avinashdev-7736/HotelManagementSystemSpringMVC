package com.hotelmanagement.repository.impl;

import com.hotelmanagement.config.HibernateUtil;
import com.hotelmanagement.model.entity.Room;
import com.hotelmanagement.model.enums.RoomStatus;
import com.hotelmanagement.repository.interfaces.RoomRepository;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import java.util.List;
import java.util.Optional;

public class RoomRepositoryImpl
        implements RoomRepository {

    private final SessionFactory sessionFactory;

    public RoomRepositoryImpl() {
        this.sessionFactory =
                HibernateUtil.getSessionFactory();
    }

    @Override
    public Room save(Room room) {

        Transaction transaction = null;

        try(Session session =
                    sessionFactory.openSession()) {

            transaction =
                    session.beginTransaction();

            session.persist(room);

            transaction.commit();

            return room;

        } catch (Exception e) {

            if(transaction != null) {
                transaction.rollback();
            }

            throw new RuntimeException(
                    "Failed to save room",
                    e
            );
        }
    }

    @Override
    public Optional<Room> findById(Long roomId) {

        try(Session session =
                    sessionFactory.openSession()) {

            return Optional.ofNullable(
                    session.get(
                            Room.class,
                            roomId
                    )
            );
        }
    }

    @Override
    public Optional<Room> findByRoomNumber(
            String roomNumber) {

        try(Session session =
                    sessionFactory.openSession()) {

            Room room =
                    session.createQuery(
                                    """
                                    FROM Room
                                    WHERE roomNumber = :roomNumber
                                    """,
                                    Room.class
                            )
                            .setParameter(
                                    "roomNumber",
                                    roomNumber
                            )
                            .uniqueResult();

            return Optional.ofNullable(room);
        }
    }

    @Override
    public List<Room> findAll() {

        try(Session session =
                    sessionFactory.openSession()) {

            return session.createQuery(
                            "FROM Room",
                            Room.class
                    )
                    .list();
        }
    }

    @Override
    public List<Room> findByStatus(
            RoomStatus roomStatus) {

        try(Session session =
                    sessionFactory.openSession()) {

            return session.createQuery(
                            """
                            FROM Room
                            WHERE roomStatus = :roomStatus
                            """,
                            Room.class
                    )
                    .setParameter(
                            "roomStatus",
                            roomStatus
                    )
                    .list();
        }
    }

    @Override
    public void update(Room room) {

        Transaction transaction = null;

        try(Session session =
                    sessionFactory.openSession()) {

            transaction =
                    session.beginTransaction();

            session.merge(room);

            transaction.commit();

        } catch (Exception e) {

            if(transaction != null) {
                transaction.rollback();
            }

            throw new RuntimeException(
                    "Failed to update room",
                    e
            );
        }
    }

    @Override
    public void delete(Long roomId) {

        Transaction transaction = null;

        try(Session session =
                    sessionFactory.openSession()) {

            transaction =
                    session.beginTransaction();

            Room room =
                    session.get(
                            Room.class,
                            roomId
                    );

            if(room != null) {
                session.remove(room);
            }

            transaction.commit();

        } catch (Exception e) {

            if(transaction != null) {
                transaction.rollback();
            }

            throw new RuntimeException(
                    "Failed to delete room",
                    e
            );
        }
    }
}