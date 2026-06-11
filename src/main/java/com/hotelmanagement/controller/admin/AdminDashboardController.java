package com.hotelmanagement.controller.admin;

import com.hotelmanagement.model.dto.DashboardReportDTO;
import com.hotelmanagement.service.impl.DashboardServiceImpl;
import com.hotelmanagement.service.interfaces.DashboardService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AdminDashboardController {

    private final DashboardService dashboardService;

    public AdminDashboardController() {
        dashboardService = new DashboardServiceImpl();
    }

    @GetMapping("/admin/dashboard")
    public String showDashboard(Model model) {
        DashboardReportDTO dashboard = dashboardService.getDashboardData();
        model.addAttribute("dashboard", dashboard);
        return "admin/dashboard";
    }
}