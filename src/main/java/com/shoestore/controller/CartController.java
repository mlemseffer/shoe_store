package com.shoestore.controller;

import com.shoestore.model.CartItem;
import com.shoestore.service.CartService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/cart")
public class CartController {
    
    @Autowired
    private CartService cartService;
    
    @GetMapping
    public String viewCart(HttpSession session, Model model) {
        String sessionId = session.getId();
        List<CartItem> cartItems = cartService.getCartItems(sessionId);
        Double total = cartService.getCartTotal(sessionId);
        
        model.addAttribute("cartItems", cartItems);
        model.addAttribute("total", total);
        return "cart";
    }
    
    @PostMapping("/add")
    public String addToCart(@RequestParam Long shoeId,
                           @RequestParam(defaultValue = "1") Integer quantity,
                           HttpSession session) {
        String sessionId = session.getId();
        cartService.addToCart(sessionId, shoeId, quantity);
        return "redirect:/cart";
    }
    
    @PostMapping("/remove/{id}")
    public String removeFromCart(@PathVariable Long id) {
        cartService.removeFromCart(id);
        return "redirect:/cart";
    }
    
    @PostMapping("/update/{id}")
    public String updateQuantity(@PathVariable Long id,
                                @RequestParam Integer quantity) {
        cartService.updateQuantity(id, quantity);
        return "redirect:/cart";
    }
    
    @PostMapping("/clear")
    public String clearCart(HttpSession session) {
        String sessionId = session.getId();
        cartService.clearCart(sessionId);
        return "redirect:/cart";
    }
    
    @GetMapping("/checkout")
    public String checkout(HttpSession session, Model model) {
        String sessionId = session.getId();
        List<CartItem> cartItems = cartService.getCartItems(sessionId);
        Double total = cartService.getCartTotal(sessionId);
        
        model.addAttribute("cartItems", cartItems);
        model.addAttribute("total", total);
        return "checkout";
    }
}
