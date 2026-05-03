package com.srinivas.ecommerce.controller;

import com.srinivas.ecommerce.repository.OrderRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class OrderController {

    private final OrderRepository orderRepo;

    public OrderController(OrderRepository orderRepo){
        this.orderRepo = orderRepo;
    }

    @GetMapping("/orders")
    public String viewOrders(Model model){
        model.addAttribute("orders", orderRepo.findAll());
        return "orders";
    }
}