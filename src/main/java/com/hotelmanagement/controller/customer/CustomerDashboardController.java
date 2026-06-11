package com.hotelmanagement.controller.customer;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class CustomerDashboardController {

    @GetMapping("/customer/dashboard")
    public String showDashboard() {
        return "customer/dashboard";
    }
}