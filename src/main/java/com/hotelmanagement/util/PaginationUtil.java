package com.hotelmanagement.util;

public final class PaginationUtil {

    private PaginationUtil() {
    }

    public static int calculateOffset(
            int pageNumber,
            int pageSize) {

        return (pageNumber - 1)
                * pageSize;
    }
}