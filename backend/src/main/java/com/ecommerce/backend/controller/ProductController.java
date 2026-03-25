package com.ecommerce.backend.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import com.ecommerce.backend.service.ProductService;
import com.ecommerce.backend.dto.response.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/products")
@Tag(name = "Product Controller", description = "APIs for product management")
@CrossOrigin(origins = "*")
public class ProductController {
    
    @Autowired
    private ProductService productService;
    
    @GetMapping("/test")
    public String test() {
        return "ProductController is working!";
    }
}