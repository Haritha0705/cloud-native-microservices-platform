package com.ecommerce.microservices.product_service.dto.res;

import java.math.BigDecimal;

public record ProductRes (
        String name,
        String description,
        BigDecimal price) {
}
