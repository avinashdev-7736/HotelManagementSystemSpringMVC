package com.hotelmanagement.controller.admin;

import com.hotelmanagement.service.impl.UserServiceImpl;
import com.hotelmanagement.service.interfaces.UserService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class UserManagementController {

    private final UserService userService;

    public UserManagementController() {
        userService = new UserServiceImpl();
    }

    @GetMapping("/admin/users")
    public String showUsers(Model model) {
        model.addAttribute("users", userService.getAllUsers());
        return "admin/users";
    }
}