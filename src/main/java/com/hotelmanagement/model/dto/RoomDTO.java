package com.hotelmanagement.model.dto;

import java.math.BigDecimal;

public class RoomDTO {

    private Long roomId;

    private String roomNumber;

    private String roomType;

    private BigDecimal price;

    private String roomStatus;

    public RoomDTO() {
    }

    public RoomDTO(
            Long roomId,
            String roomNumber,
            String roomType,
            BigDecimal price,
            String roomStatus) {

        this.roomId = roomId;
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.price = price;
        this.roomStatus = roomStatus;
    }

    // Getters & Setters

    public Long getRoomId() {
        return roomId;
    }

    public void setRoomId(Long roomId) {
        this.roomId = roomId;
    }

    public String getRoomNumber() {
        return roomNumber;
    }

    public void setRoomNumber(String roomNumber) {
        this.roomNumber = roomNumber;
    }

    public String getRoomType() {
        return roomType;
    }

    public void setRoomType(String roomType) {
        this.roomType = roomType;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public String getRoomStatus() {
        return roomStatus;
    }

    public void setRoomStatus(String roomStatus) {
        this.roomStatus = roomStatus;
    }
}