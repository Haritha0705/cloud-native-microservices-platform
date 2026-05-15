package com.ecommerce.microservices.product_service.repository;

import com.ecommerce.microservices.product_service.model.Product;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ProductRepository extends MongoRepository<Product, String> {}
