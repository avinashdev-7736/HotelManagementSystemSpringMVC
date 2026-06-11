package com.hotelmanagement.model.dto;

public class DashboardReportDTO {

    private long totalRooms;

    private long availableRooms;

    private long occupiedRooms;

    private long totalBookings;

    private long totalPayments;

    public DashboardReportDTO() {
    }

    public DashboardReportDTO(
            long totalRooms,
            long availableRooms,
            long occupiedRooms,
            long totalBookings,
            long totalPayments) {

        this.totalRooms = totalRooms;
        this.availableRooms = availableRooms;
        this.occupiedRooms = occupiedRooms;
        this.totalBookings = totalBookings;
        this.totalPayments = totalPayments;
    }

    // Getters & Setters

    public long getTotalRooms() {
        return totalRooms;
    }

    public void setTotalRooms(long totalRooms) {
        this.totalRooms = totalRooms;
    }

    public long getAvailableRooms() {
        return availableRooms;
    }

    public void setAvailableRooms(long availableRooms) {
        this.availableRooms = availableRooms;
    }

    public long getTotalBookings() {
        return totalBookings;
    }

    public void setTotalBookings(long totalBookings) {
        this.totalBookings = totalBookings;
    }

    public long getOccupiedRooms() {
        return occupiedRooms;
    }

    public void setOccupiedRooms(long occupiedRooms) {
        this.occupiedRooms = occupiedRooms;
    }

    public long getTotalPayments() {
        return totalPayments;
    }

    public void setTotalPayments(long totalPayments) {
        this.totalPayments = totalPayments;
    }
}