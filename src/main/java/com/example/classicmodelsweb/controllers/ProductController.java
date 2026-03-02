package com.example.classicmodelsweb.controllers;

import com.example.classicmodelsweb.repositories.ProductRepository;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/products")
public class ProductController {

    private final ProductRepository productRepository;

    public ProductController(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @GetMapping
    public String list(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            Model model
    ) {
        var pageable = PageRequest.of(page, size, Sort.by("productCode").ascending());
        var productsPage = productRepository.findAll(pageable);

        model.addAttribute("productsPage", productsPage);
        model.addAttribute("size", size);

        return "products/list";
    }
}
