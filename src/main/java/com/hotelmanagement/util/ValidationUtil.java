package com.hotelmanagement.util;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.regex.Pattern;

public final class ValidationUtil {

    private ValidationUtil() {
    }

    private static final Pattern EMAIL_PATTERN =
            Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z0-9.-]+$");

    private static final Pattern PHONE_PATTERN =
            Pattern.compile("^[0-9]{10,15}$");

    private static final Pattern USERNAME_PATTERN =
            Pattern.compile("^[a-zA-Z0-9_]{4,20}$");

    private static final Pattern NAME_PATTERN =
            Pattern.compile("^[a-zA-Z\\s]{2,50}$");

    // ===== Email Validation =====
    public static boolean isValidEmail(String email) {
        return email != null && EMAIL_PATTERN.matcher(email).matches();
    }

    // ===== Password Validation (minimum 6 chars, should include letters & numbers) =====
    public static boolean isValidPassword(String password) {
        if (password == null || password.length() < 6) {
            return false;
        }
        // Check for at least one letter and one number
        boolean hasLetter = password.matches(".*[a-zA-Z].*");
        boolean hasDigit = password.matches(".*\\d.*");
        return hasLetter && hasDigit;
    }

    // ===== Phone Validation =====
    public static boolean isValidPhone(String phone) {
        return phone != null && PHONE_PATTERN.matcher(phone).matches();
    }

    // ===== Username Validation =====
    public static boolean isValidUsername(String username) {
        return username != null && USERNAME_PATTERN.matcher(username).matches();
    }

    // ===== Name Validation =====
    public static boolean isValidName(String name) {
        return name != null && NAME_PATTERN.matcher(name).matches();
    }

    // ===== BigDecimal / Price Validation =====
    public static boolean isValidPrice(BigDecimal price) {
        return price != null && price.compareTo(BigDecimal.ZERO) > 0;
    }

    public static boolean isValidAmount(BigDecimal amount) {
        return amount != null && amount.compareTo(BigDecimal.ZERO) > 0;
    }

    // ===== Room Number Validation =====
    public static boolean isValidRoomNumber(String roomNumber) {
        return roomNumber != null && !roomNumber.trim().isEmpty() && roomNumber.length() <= 20;
    }

    // ===== Date Validation =====
    public static boolean isFutureDate(LocalDate date) {
        return date != null && date.isAfter(LocalDate.now());
    }

    public static boolean isPastOrToday(LocalDate date) {
        return date != null && !date.isAfter(LocalDate.now());
    }

    public static boolean isValidDateRange(LocalDate startDate, LocalDate endDate) {
        if (startDate == null || endDate == null) {
            return false;
        }
        return endDate.isAfter(startDate);
    }

    public static boolean isBookingDateValid(LocalDate checkIn, LocalDate checkOut) {
        if (checkIn == null || checkOut == null) {
            return false;
        }
        // Check-in must be today or later, check-out must be after check-in
        LocalDate today = LocalDate.now();
        return !checkIn.isBefore(today) && checkOut.isAfter(checkIn);
    }

    // ===== Exact Amount Validation for Payments =====
    public static boolean isExactPaymentAmount(BigDecimal required, BigDecimal provided) {
        if (required == null || provided == null) {
            return false;
        }
        // Allow for small rounding differences (cents)
        return provided.compareTo(required) == 0;
    }

    public static boolean isPaymentAmountValid(BigDecimal required, BigDecimal provided) {
        if (required == null || provided == null) {
            return false;
        }
        // Payment must be >= required (no partial payments)
        return provided.compareTo(required) >= 0;
    }

    // ===== String Length Validations =====
    public static boolean isValidStringLength(String str, int minLength, int maxLength) {
        if (str == null) {
            return false;
        }
        int length = str.trim().length();
        return length >= minLength && length <= maxLength;
    }

    public static boolean isNotBlank(String str) {
        return str != null && !str.trim().isEmpty();
    }
}