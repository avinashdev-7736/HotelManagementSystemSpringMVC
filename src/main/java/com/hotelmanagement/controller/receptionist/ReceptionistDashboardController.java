package com.hotelmanagement.controller.receptionist;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ReceptionistDashboardController {

    @GetMapping("/receptionist/dashboard")
    public String showDashboard() {
        return "receptionist/dashboard";
    }
}