package com.ecommerce.microservices.product_service.dto.req;

import java.math.BigDecimal;

public record ProductReq (
        String name,
        String description,
        BigDecimal price
) {}
