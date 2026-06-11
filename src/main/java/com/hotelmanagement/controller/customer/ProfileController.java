package com.hotelmanagement.controller.customer;

import com.hotelmanagement.model.entity.Customer;
import com.hotelmanagement.model.entity.User;
import com.hotelmanagement.service.impl.CustomerServiceImpl;
import com.hotelmanagement.service.interfaces.CustomerService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ProfileController {

    private final CustomerService customerService;

    public ProfileController() {
        customerService = new CustomerServiceImpl();
    }

    @GetMapping("/customer/profile")
    public String showProfile(HttpServletRequest request, Model model) {

        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("loggedInUser");
        Customer customer = customerService.getCustomerByUserId(user.getUserId());
        model.addAttribute("customer", customer);
        return "customer/profile";
    }

    @PostMapping("/customer/profile")
    public String updateProfile(
            @RequestParam("customerId") Long customerId,
            @RequestParam("firstName") String firstName,
            @RequestParam("lastName") String lastName,
            @RequestParam("email") String email,
            @RequestParam("phone") String phone) {

        Customer customer = customerService.getCustomerById(customerId);
        customer.setFirstName(firstName);
        customer.setLastName(lastName);
        customer.setEmail(email);

        customer.setPhone(phone);
        customerService.updateCustomer(customer);
        return "redirect:/customer/profile";
    }
}