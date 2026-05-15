package com.ecommerce.microservices.product_service.service;

import com.ecommerce.microservices.product_service.dto.req.ProductReq;
import com.ecommerce.microservices.product_service.dto.res.ProductRes;
import com.ecommerce.microservices.product_service.model.Product;
import com.ecommerce.microservices.product_service.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@RequiredArgsConstructor
@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductRes createProduct(ProductReq productReq) {
        Product product = Product.builder()
                .name(productReq.name())
                .description(productReq.description())
                .price(productReq.price())
                .build();
        productRepository.save(product);
        log.info("Product {} created", product);
        return new ProductRes(product.getName(), product.getDescription(), product.getPrice());
    }

    public List<ProductRes> getAllProducts() {
        return productRepository.findAll()
                .stream()
                .map(product -> new ProductRes(product.getName(), product.getDescription(), product.getPrice()))
                .toList();
    }
}
