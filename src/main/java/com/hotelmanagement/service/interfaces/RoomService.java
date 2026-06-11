package com.hotelmanagement.service.interfaces;

import com.hotelmanagement.model.entity.Room;
import com.hotelmanagement.model.enums.RoomStatus;

import java.util.List;

public interface RoomService {

    Room createRoom(Room room);

    Room getRoomById(Long roomId);

    Room getRoomByRoomNumber(
            String roomNumber);

    List<Room> getAllRooms();

    List<Room> getRoomsByStatus(
            RoomStatus roomStatus);

    void updateRoom(Room room);

    void deleteRoom(Long roomId);

    void markRoomUnderMaintenance(Long roomId);

}