package com.shoestore.service;

import com.shoestore.model.CartItem;
import com.shoestore.model.Shoe;
import com.shoestore.repository.CartItemRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CartService {
    
    @Autowired
    private CartItemRepository cartItemRepository;
    
    @Autowired
    private ShoeService shoeService;
    
    public List<CartItem> getCartItems(String sessionId) {
        return cartItemRepository.findBySessionId(sessionId);
    }
    
    public CartItem addToCart(String sessionId, Long shoeId, Integer quantity) {
        Optional<Shoe> shoeOpt = shoeService.getShoeById(shoeId);
        if (shoeOpt.isEmpty()) {
            throw new RuntimeException("Chaussure non trouvée");
        }
        
        Shoe shoe = shoeOpt.get();
        Optional<CartItem> existingItem = cartItemRepository.findBySessionIdAndShoeId(sessionId, shoeId);
        
        if (existingItem.isPresent()) {
            CartItem item = existingItem.get();
            item.setQuantity(item.getQuantity() + quantity);
            return cartItemRepository.save(item);
        } else {
            CartItem newItem = new CartItem();
            newItem.setSessionId(sessionId);
            newItem.setShoe(shoe);
            newItem.setQuantity(quantity);
            return cartItemRepository.save(newItem);
        }
    }
    
    public void removeFromCart(Long cartItemId) {
        cartItemRepository.deleteById(cartItemId);
    }
    
    public void updateQuantity(Long cartItemId, Integer quantity) {
        Optional<CartItem> itemOpt = cartItemRepository.findById(cartItemId);
        if (itemOpt.isPresent()) {
            CartItem item = itemOpt.get();
            item.setQuantity(quantity);
            cartItemRepository.save(item);
        }
    }
    
    @Transactional
    public void clearCart(String sessionId) {
        cartItemRepository.deleteBySessionId(sessionId);
    }
    
    public Double getCartTotal(String sessionId) {
        List<CartItem> items = getCartItems(sessionId);
        return items.stream()
                .mapToDouble(CartItem::getSubtotal)
                .sum();
    }
}
