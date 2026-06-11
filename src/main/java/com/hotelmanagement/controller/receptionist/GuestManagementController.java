package com.hotelmanagement.controller.receptionist;

import com.hotelmanagement.service.impl.CustomerServiceImpl;
import com.hotelmanagement.service.interfaces.CustomerService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class GuestManagementController {

    private final CustomerService customerService;

    public GuestManagementController() {
        customerService = new CustomerServiceImpl();
    }

    @GetMapping("/receptionist/guests")
    public String showGuests(Model model) {
        model.addAttribute("customers", customerService.getAllCustomers());
        return "receptionist/guests";
    }
}