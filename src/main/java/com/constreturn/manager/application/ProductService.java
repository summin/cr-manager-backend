package com.constreturn.manager.application;

import com.constreturn.manager.domain.product.dto.ProductRequestDto;
import com.constreturn.manager.domain.product.Product;
import com.constreturn.manager.domain.product.IProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class ProductService {
    private final IProductRepository productRepository;

    @Autowired
    public ProductService(IProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public Product addProduct(ProductRequestDto request, String userId) {
        Product product = new Product();
        product.setName(request.getName());
        product.setDescription(request.getDescription());
        product.setPrice(request.getPrice());
        product.setCategory(request.getCategory());
        product.setCreatedBy(userId);
        product.setCreatedAt(LocalDateTime.now());
        
        return productRepository.save(product);
    }

    public List<Product> searchProducts(String searchTerm) {
        if (searchTerm == null || searchTerm.trim().isEmpty()) {
            return productRepository.findAllByOrderByName();
        }
        return productRepository.searchByName(searchTerm);
    }
}

