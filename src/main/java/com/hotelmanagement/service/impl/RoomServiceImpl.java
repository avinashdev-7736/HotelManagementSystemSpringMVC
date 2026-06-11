package com.hotelmanagement.service.impl;

import com.hotelmanagement.exception.BusinessException;
import com.hotelmanagement.exception.RoomNotFoundException;
import com.hotelmanagement.model.entity.Room;
import com.hotelmanagement.model.enums.RoomStatus;
import com.hotelmanagement.repository.impl.RoomRepositoryImpl;
import com.hotelmanagement.repository.interfaces.RoomRepository;
import com.hotelmanagement.service.interfaces.RoomService;

import java.math.BigDecimal;
import java.util.List;

public class RoomServiceImpl
        implements RoomService {

    private final RoomRepository roomRepository;

    public RoomServiceImpl() {

        this.roomRepository =
                new RoomRepositoryImpl();
    }

    @Override
    public Room createRoom(Room room) {

        validateRoom(room);

        return roomRepository.save(room);
    }

    @Override
    public Room getRoomById(Long roomId) {

        return roomRepository.findById(roomId)
                .orElseThrow(
                        () -> new RoomNotFoundException(
                                "Room not found with id : "
                                        + roomId
                        )
                );
    }

    @Override
    public Room getRoomByRoomNumber(
            String roomNumber) {

        return roomRepository.findByRoomNumber(
                        roomNumber
                )
                .orElseThrow(
                        () -> new RoomNotFoundException(
                                "Room not found with number : "
                                        + roomNumber
                        )
                );
    }

    @Override
    public List<Room> getAllRooms() {

        return roomRepository.findAll();
    }

    @Override
    public List<Room> getRoomsByStatus(
            RoomStatus roomStatus) {

        return roomRepository.findByStatus(
                roomStatus
        );
    }

    @Override
    public void updateRoom(Room room) {

        validateRoom(room);

        roomRepository.update(room);
    }

    @Override
    public void deleteRoom(Long roomId) {

        getRoomById(roomId);

        roomRepository.delete(roomId);
    }

    @Override
    public void markRoomUnderMaintenance(
            Long roomId) {

        Room room =
                getRoomById(roomId);

        room.setRoomStatus(
                RoomStatus.MAINTENANCE
        );

        roomRepository.update(room);
    }

    private void validateRoom(
            Room room) {

        if(room == null) {

            throw new BusinessException(
                    "Room cannot be null"
            );
        }

        if(room.getRoomNumber() == null
                || room.getRoomNumber().isBlank()) {

            throw new BusinessException(
                    "Room number is required"
            );
        }

        if(room.getRoomType() == null) {

            throw new BusinessException(
                    "Room type is required"
            );
        }

        if(room.getRoomStatus() == null) {

            throw new BusinessException(
                    "Room status is required"
            );
        }

        if(room.getPrice() == null
                || room.getPrice().compareTo(
                BigDecimal.ZERO) <= 0) {

            throw new BusinessException(
                    "Room price must be greater than zero"
            );
        }
    }
}