package com.hotelmanagement.controller.admin;

import com.hotelmanagement.service.impl.ReportServiceImpl;
import com.hotelmanagement.service.interfaces.ReportService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ReportController {

    private final ReportService reportService;

    public ReportController() {
        reportService =
                new ReportServiceImpl();
    }

    @GetMapping("/admin/reports")
    public String showReports(Model model) {

        model.addAttribute(
                "bookings",
                reportService.generateBookingReport());

        model.addAttribute(
                "payments",
                reportService.generatePaymentReport());

        model.addAttribute(
                "rooms",
                reportService.generateRoomReport());

        model.addAttribute(
                "totalBookings",
                reportService.getTotalBookings());

        model.addAttribute(
                "totalPayments",
                reportService.getTotalPayments());

        model.addAttribute(
                "totalRooms",
                reportService.getTotalRooms());

        model.addAttribute(
                "availableRooms",
                reportService.getAvailableRooms());

        model.addAttribute(
                "occupiedRooms",
                reportService.getOccupiedRooms());

        model.addAttribute(
                "totalRevenue",
                reportService.getTotalRevenue());

        return "admin/reports";
    }

}
