package com.example.classicmodelsweb.controllers;

import com.example.classicmodelsweb.repositories.PaymentRepository;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/payments")
public class PaymentController {

    private final PaymentRepository paymentRepository;

    public PaymentController(PaymentRepository paymentRepository) {
        this.paymentRepository = paymentRepository;
    }

    @GetMapping
    public String list(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            Model model
    ) {
        var pageable = PageRequest.of(page, size, Sort.by("checkNumber").ascending());
        var paymentsPage = paymentRepository.findAll(pageable);

        model.addAttribute("paymentsPage", paymentsPage);
        model.addAttribute("size", size);

        return "payments/list";
    }
}
