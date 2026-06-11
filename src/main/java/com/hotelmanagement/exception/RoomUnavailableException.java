package com.hotelmanagement.exception;

public class RoomUnavailableException
        extends RuntimeException {

    public RoomUnavailableException(
            String message) {
        super(message);
    }
}