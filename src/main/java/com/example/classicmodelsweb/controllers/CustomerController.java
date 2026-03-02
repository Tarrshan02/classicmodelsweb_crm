package com.example.classicmodelsweb.controllers;

import com.example.classicmodelsweb.repositories.CustomerRepository;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/customers")
public class CustomerController {

    private final CustomerRepository customerRepository;

    public CustomerController(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @GetMapping
    public String list(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            Model model
    ) {
        var pageable = PageRequest.of(page, size, Sort.by("customerNumber").ascending());
        var customersPage = customerRepository.findAll(pageable);

        model.addAttribute("customersPage", customersPage);
        model.addAttribute("size", size);

        return "customers/list";
    }
}
