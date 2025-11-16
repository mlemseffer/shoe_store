package com.shoestore.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "cart_items")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CartItem {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    @JoinColumn(name = "shoe_id")
    private Shoe shoe;
    
    private Integer quantity;
    
    private String sessionId;
    
    public Double getSubtotal() {
        return shoe.getPrice() * quantity;
    }
}
