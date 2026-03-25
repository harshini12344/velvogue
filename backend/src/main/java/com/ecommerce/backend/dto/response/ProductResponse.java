package com.ecommerce.backend.dto.response;

import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class ProductResponse {
    private Long id;
    private String name;
    private String description;
    private Double price;
    private Double originalPrice;
    private Integer discount;
    private Integer stock;
    private String brand;
    private String category;
    private String subcategory;
    private String gender;
    private List<String> images;
    private List<String> sizes;
    private List<String> colors;
    private String fabric;
    private String sleeve;
    private String pattern;
    private Double rating;
    private Integer reviewCount;
    private Boolean inStock;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}