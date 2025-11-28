package com.constreturn.manager.port.rest.controller;

import com.constreturn.manager.domain.product.dto.ProductRequestDto;
import com.constreturn.manager.domain.product.Product;
import com.constreturn.manager.application.ProductService;
import com.constreturn.manager.infrastructure.config.JwtUtil;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@CrossOrigin(origins = "http://localhost:3001")
public class ProductController {
    private final ProductService productService;
    private final JwtUtil jwtUtil;

    @Autowired
    public ProductController(ProductService productService, JwtUtil jwtUtil) {
        this.productService = productService;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping
    public ResponseEntity<Product> addProduct(
            @Valid @RequestBody ProductRequestDto request,
            @RequestHeader("Authorization") String authHeader) {
        try {
            String token = authHeader.substring(7); // Remove "Bearer " prefix
            String username = jwtUtil.extractUsername(token);
            
            if (!jwtUtil.validateToken(token, username)) {
                return ResponseEntity.status(401).build();
            }

            // Get user ID from token
            String userId = jwtUtil.extractUserId(token);
            if (userId == null) {
                return ResponseEntity.status(401).build();
            }
            Product product = productService.addProduct(request, userId);
            return ResponseEntity.ok(product);
        } catch (Exception e) {
            return ResponseEntity.status(401).build();
        }
    }

    @GetMapping("/search")
    public ResponseEntity<List<Product>> searchProducts(
            @RequestParam(required = false) String q,
            @RequestHeader(value = "Authorization", required = false) String authHeader) {
        try {
            if (authHeader != null && authHeader.startsWith("Bearer ")) {
                String token = authHeader.substring(7);
                String username = jwtUtil.extractUsername(token);
                if (!jwtUtil.validateToken(token, username)) {
                    return ResponseEntity.status(401).build();
                }
            }
            List<Product> products = productService.searchProducts(q);
            return ResponseEntity.ok(products);
        } catch (Exception e) {
            return ResponseEntity.status(401).build();
        }
    }
}

