package com.example.classicmodelsweb.controllers;

import com.example.classicmodelsweb.repositories.OrderRepository;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/orders")
public class OrderController {

    private final OrderRepository orderRepository;

    public OrderController(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @GetMapping
    public String list(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            Model model
    ) {
        var pageable = PageRequest.of(page, size, Sort.by("orderNumber").ascending());
        var ordersPage = orderRepository.findAll(pageable);

        model.addAttribute("ordersPage", ordersPage);
        model.addAttribute("size", size);

        return "orders/list";
    }
}
