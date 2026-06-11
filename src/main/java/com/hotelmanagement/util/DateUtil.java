package com.hotelmanagement.util;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public final class DateUtil {

    private DateUtil() {
    }

    public static long getNumberOfDays(
            LocalDate checkIn,
            LocalDate checkOut) {

        return ChronoUnit.DAYS.between(
                checkIn,
                checkOut
        );
    }
}