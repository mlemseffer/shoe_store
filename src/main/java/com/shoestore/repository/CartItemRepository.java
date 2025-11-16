package com.shoestore.repository;

import com.shoestore.model.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CartItemRepository extends JpaRepository<CartItem, Long> {
    List<CartItem> findBySessionId(String sessionId);
    Optional<CartItem> findBySessionIdAndShoeId(String sessionId, Long shoeId);
    void deleteBySessionId(String sessionId);
}
