package com.hotelmanagement.repository.interfaces;

import com.hotelmanagement.model.entity.Room;
import com.hotelmanagement.model.enums.RoomStatus;

import java.util.List;
import java.util.Optional;

public interface RoomRepository {

    Room save(Room room);

    Optional<Room> findById(Long roomId);

    Optional<Room> findByRoomNumber(
            String roomNumber);

    List<Room> findAll();

    List<Room> findByStatus(
            RoomStatus roomStatus);

    void update(Room room);

    void delete(Long roomId);

}