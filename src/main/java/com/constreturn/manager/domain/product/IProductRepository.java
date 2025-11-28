package com.constreturn.manager.domain.product;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IProductRepository extends MongoRepository<Product, String> {
    
    @Query("{ 'name': { $regex: ?0, $options: 'i' } }")
    List<Product> searchByName(String searchTerm);
    
    List<Product> findByCategoryIgnoreCaseOrderByName(String category);
    
    List<Product> findAllByOrderByName();
}

