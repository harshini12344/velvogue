package com.ecommerce.backend.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "orders")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Order {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(unique = true)
    private String orderNumber;
    
    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
    
    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private List<OrderItem> items = new ArrayList<>();
    
    private Double subtotal;
    
    private Double shipping;
    
    private Double tax;
    
    private Double total;
    
    private String status; // PENDING, PROCESSING, SHIPPED, DELIVERED, CANCELLED
    
    private String paymentMethod;
    
    private String paymentStatus; // PAID, UNPAID, REFUNDED
    
    private String transactionId;
    
    private String shippingAddress;
    
    private String shippingCity;
    
    private String shippingState;
    
    private String shippingPincode;
    
    private String shippingPhone;
    
    private String trackingNumber;
    
    private LocalDateTime estimatedDelivery;
    
    private LocalDateTime deliveredAt;
    
    private String cancellationReason;
    
    @Column(name = "created_at")
    private LocalDateTime createdAt;
    
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
    
    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
        if (orderNumber == null) {
            orderNumber = "ORD" + System.currentTimeMillis();
        }
    }
    
    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}