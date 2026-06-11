package com.hotelmanagement.controller.admin;

import com.hotelmanagement.service.impl.PaymentServiceImpl;
import com.hotelmanagement.service.interfaces.PaymentService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PaymentManagementController {

    private final PaymentService paymentService;

    public PaymentManagementController() {
        paymentService = new PaymentServiceImpl();
    }

    @GetMapping("/admin/payments")
    public String showPayments(Model model) {
        model.addAttribute("payments", paymentService.getAllPayments());
        return "admin/payments";
    }
}