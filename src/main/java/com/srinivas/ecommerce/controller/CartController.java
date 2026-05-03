package com.srinivas.ecommerce.controller;

import com.srinivas.ecommerce.model.*;
import com.srinivas.ecommerce.service.ProductService;
import com.srinivas.ecommerce.repository.OrderRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.ui.Model;

import java.util.*;

@Controller
public class CartController {

    private final ProductService service;
    private final OrderRepository orderRepo;

    public CartController(ProductService service, OrderRepository orderRepo){
        this.service = service;
        this.orderRepo = orderRepo;
    }

    // ADD TO CART (NO REDIRECT)
    @PostMapping("/add-to-cart")
    @ResponseBody
    public void addToCart(@RequestParam int id, HttpSession session){

        List<CartItem> cart = (List<CartItem>) session.getAttribute("cart");

        if(cart == null){
            cart = new ArrayList<>();
        }

        Product p = service.getAll().stream()
                .filter(x -> x.getId() == id)
                .findFirst().orElse(null);

        boolean found = false;

        for(CartItem item : cart){
            if(item.getProduct().getId() == id){
                item.setQuantity(item.getQuantity() + 1);
                found = true;
                break;
            }
        }

        if(!found && p != null){
            cart.add(new CartItem(p, 1));
        }

        session.setAttribute("cart", cart);
    }

    // VIEW CART
    @GetMapping("/cart")
    public String viewCart(HttpSession session, Model model){

        List<CartItem> cart = (List<CartItem>) session.getAttribute("cart");
        if(cart == null) cart = new ArrayList<>();

        double total = 0;
        for(CartItem item : cart){
            total += item.getProduct().getPrice() * item.getQuantity();
        }

        model.addAttribute("cart", cart);
        model.addAttribute("total", total);

        return "cart";
    }

    // INCREASE
    @GetMapping("/increase")
    public String increase(@RequestParam int id, HttpSession session){
        List<CartItem> cart = (List<CartItem>) session.getAttribute("cart");

        for(CartItem item : cart){
            if(item.getProduct().getId() == id){
                item.setQuantity(item.getQuantity() + 1);
            }
        }

        return "redirect:/cart";
    }

    // DECREASE
    @GetMapping("/decrease")
    public String decrease(@RequestParam int id, HttpSession session){
        List<CartItem> cart = (List<CartItem>) session.getAttribute("cart");

        cart.removeIf(item -> {
            if(item.getProduct().getId() == id){
                item.setQuantity(item.getQuantity() - 1);
                return item.getQuantity() <= 0;
            }
            return false;
        });

        return "redirect:/cart";
    }

    // REMOVE
    @GetMapping("/remove")
    public String remove(@RequestParam int id, HttpSession session){
        List<CartItem> cart = (List<CartItem>) session.getAttribute("cart");

        if(cart != null){
            cart.removeIf(item -> item.getProduct().getId() == id);
        }

        return "redirect:/cart";
    }

    // CHECKOUT + SAVE ORDERS
    @GetMapping("/checkout")
    public String checkout(HttpSession session){

        List<CartItem> cart = (List<CartItem>) session.getAttribute("cart");

        int orderId = (int)(System.currentTimeMillis() / 1000);

        if(cart != null){
            for(CartItem item : cart){
                OrderEntity o = new OrderEntity();
                o.setOrderId(orderId);
                o.setProductName(item.getProduct().getName());
                o.setQuantity(item.getQuantity());
                o.setPrice(item.getProduct().getPrice());

                orderRepo.save(o);
            }
        }

        session.removeAttribute("cart");

        return "checkout";
    }
}