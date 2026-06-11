package com.hotelmanagement.controller.auth;

import com.hotelmanagement.model.entity.Customer;
import com.hotelmanagement.model.entity.User;
import com.hotelmanagement.model.enums.Role;
import com.hotelmanagement.service.impl.AuthServiceImpl;
import com.hotelmanagement.service.interfaces.AuthService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class RegisterController {

    private final AuthService authService;

    public RegisterController() {
        this.authService = new AuthServiceImpl();
    }

    @GetMapping("/register")
    public String showRegistrationPage() {
        return "auth/register";
    }

    @PostMapping("/register")
    public String register(
            @RequestParam("username") String username,
            @RequestParam("password") String password,

            @RequestParam("firstName") String firstName,
            @RequestParam("lastName") String lastName,

            @RequestParam("email") String email,
            @RequestParam("phone") String phone,
            Model model) {

        User user = new User();
        user.setUsername(username);
        user.setPassword(password);
        user.setRole(Role.CUSTOMER);

        Customer customer = new Customer();
        customer.setFirstName(firstName);
        customer.setLastName(lastName);
        customer.setEmail(email);
        customer.setPhone(phone);

        authService.register(user, customer);
        return "redirect:/login";
    }
}
