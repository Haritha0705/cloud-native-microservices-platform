package com.ecommerce.microservices.product_service.controller;

import com.ecommerce.microservices.product_service.dto.req.ProductReq;
import com.ecommerce.microservices.product_service.dto.res.ProductRes;
import com.ecommerce.microservices.product_service.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ProductRes createProduct(@RequestBody ProductReq productReq) {
        return productService.createProduct(productReq);
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<ProductRes> getAllProducts() {
        return productService.getAllProducts();
    }
}
