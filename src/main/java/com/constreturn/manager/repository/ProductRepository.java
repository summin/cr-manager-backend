package com.constreturn.manager.repository;

import com.constreturn.manager.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    
    @Query("SELECT p FROM Product p WHERE LOWER(p.name) LIKE LOWER(CONCAT('%', :searchTerm, '%')) ORDER BY p.name")
    List<Product> searchByName(@Param("searchTerm") String searchTerm);
    
    List<Product> findByCategoryIgnoreCaseOrderByName(String category);
    
    List<Product> findAllByOrderByName();
}

