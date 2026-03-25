package com.ecommerce.backend.dto.request;

import jakarta.validation.constraints.*;
import lombok.Data;
import java.util.List;

@Data
public class ProductRequest {
    
    @NotBlank(message = "Product name is required")
    @Size(min = 3, max = 100, message = "Product name must be between 3 and 100 characters")
    private String name;
    
    @Size(max = 2000, message = "Description cannot exceed 2000 characters")
    private String description;
    
    @NotNull(message = "Price is required")
    @Positive(message = "Price must be positive")
    private Double price;
    
    @Positive(message = "Original price must be positive")
    private Double originalPrice;
    
    private Integer discount;
    
    @NotNull(message = "Stock is required")
    @Min(value = 0, message = "Stock cannot be negative")
    private Integer stock;
    
    private String brand;
    
    @NotBlank(message = "Category is required")
    private String category;
    
    private String subcategory;
    
    private String gender;
    
    private List<String> images;
    
    private List<String> sizes;
    
    private List<String> colors;
    
    private String fabric;
    
    private String sleeve;
    
    private String pattern;
}