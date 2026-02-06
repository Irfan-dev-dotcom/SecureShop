package com.example.SecureShop.controller;


import com.example.SecureShop.model.Product;
import com.example.SecureShop.service.ProductService;
import jakarta.persistence.Entity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductService productService;

    @GetMapping
    public List<Product> getProduct(){
        return productService.getAllProducts();
    }
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public Product addproduct(@RequestBody Product product){
        return productService.addProduct(product);
    }
}
