package com.example.session09_it210_bai1.controller;

import com.example.session09_it210_bai1.model.dto.Product;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/cart")
public class CartController {
    @GetMapping("/add")
    public String showShop(Model model) {
        List<Product> products = List.of(
                new Product("P01", "iPhone 15", 1000),
                new Product("P02", "Macbook M3", 2000)
        );
        model.addAttribute("products", products);
        return "add";
    }
    @PostMapping("/add")
    public String addToCart(@RequestParam("productName") String productName, HttpSession session) {
        List<String> cart = (List<String>) session.getAttribute("myCart");
        if (cart == null) {
            cart = new ArrayList<>();
        }
        cart.add(productName);
        session.setAttribute("myCart", cart);
        return "redirect:/cart/checkout";
    }
    @GetMapping("/checkout")
    public String viewCheckout(HttpSession session, Model model) {
        List<String> cart = (List<String>) session.getAttribute("myCart");
        if (cart == null || cart.isEmpty()) {
            model.addAttribute("items", "Giỏ hàng của bạn đang trống không!");
        } else {
            model.addAttribute("items", "Danh sách sản phẩm bạn đã chọn:");
            model.addAttribute("cartItems", cart);
        }
        return "checkout";
    }
}