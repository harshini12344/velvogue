package com.ecommerce.backend.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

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
    @JoinColumn(name = "cart_id")
    private Cart cart;
    
    @ManyToOne
    @JoinColumn(name = "product_id")
    private Product product;
    
    private String productName;
    
    private String productImage;
    
    private Double price;
    
    private Integer quantity;
    
    private String size;
    
    private String color;
    
    // Remove the subtotal field since we calculate it on demand
    // private Double subtotal;
    
    @PrePersist
    @PreUpdate
    protected void calculateSubtotal() {
        // This method can be empty or removed since we don't store subtotal
    }
    
    // Helper method to get calculated subtotal
    public Double getSubtotal() {
        if (price != null && quantity != null) {
            return price * quantity;
        }
        return 0.0;
    }
}