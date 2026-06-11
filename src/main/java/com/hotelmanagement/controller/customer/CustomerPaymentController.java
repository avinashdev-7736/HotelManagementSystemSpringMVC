package com.hotelmanagement.controller.customer;

import com.hotelmanagement.model.entity.Customer;
import com.hotelmanagement.model.entity.User;
import com.hotelmanagement.service.impl.CustomerServiceImpl;
import com.hotelmanagement.service.impl.PaymentServiceImpl;
import com.hotelmanagement.service.interfaces.CustomerService;
import com.hotelmanagement.service.interfaces.PaymentService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class CustomerPaymentController {

    private final PaymentService paymentService;
    private final CustomerService customerService;

    public CustomerPaymentController() {

        paymentService =
                new PaymentServiceImpl();

        customerService =
                new CustomerServiceImpl();
    }

    @GetMapping("/customer/payments")
    public String showPayments(
            HttpServletRequest request,
            Model model) {

        HttpSession session =
                request.getSession();

        User user =
                (User) session.getAttribute(
                        "loggedInUser");

        Customer customer =
                customerService.getCustomerByUserId(
                        user.getUserId());

        model.addAttribute(
                "payments",
                paymentService.getPaymentsByCustomerId(
                        customer.getCustomerId()));

        return "customer/payments";
    }
}