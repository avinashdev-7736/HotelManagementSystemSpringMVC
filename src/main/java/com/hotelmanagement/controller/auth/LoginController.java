package com.hotelmanagement.controller.auth;

import com.hotelmanagement.exception.BusinessException;
import com.hotelmanagement.exception.InvalidCredentialsException;
import com.hotelmanagement.model.entity.User;
import com.hotelmanagement.service.impl.AuthServiceImpl;
import com.hotelmanagement.service.interfaces.AuthService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class LoginController {

    private final AuthService authService;

    public LoginController() {
        this.authService = new AuthServiceImpl();
    }

    @GetMapping("/login")
    public String showLoginPage() {
        return "auth/login";
    }

    @PostMapping("/login")
    public String login(
            @RequestParam("username") String username,
            @RequestParam("password") String password,
            HttpServletRequest request,
            Model model) {

        User user = authService.login(username, password);
        HttpSession existingSession = request.getSession(false);
        if (existingSession != null) {
            existingSession.invalidate();
        }

        HttpSession session = request.getSession(true);
        session.setAttribute("loggedInUser", user);

        switch (user.getRole()) {

            case ADMIN:
                return "redirect:/admin/dashboard";

            case CUSTOMER:
                return "redirect:/customer/dashboard";

            case RECEPTIONIST:
                return "redirect:/receptionist/dashboard";

            default:
                throw new BusinessException("Invalid Role");
        }
}   }