package com.srinivas.ecommerce.controller;

import com.srinivas.ecommerce.service.ProductService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service){
        this.service = service;
    }

    @GetMapping("/")
    public String home(){
        return "index";
    }

    @GetMapping("/products")
    public String getProducts(@RequestParam int category, Model model){
        model.addAttribute("products", service.getByCategory(category));
        return "products";
    }
}