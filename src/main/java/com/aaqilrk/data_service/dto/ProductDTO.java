package com.aaqilrk.data_service.dto;

import java.time.LocalDateTime;
import java.math.BigDecimal;

public record ProductDTO(
        Long id,
        String sku,
        String name,
        String description,
        BigDecimal unitPrice,
        String imageUrl,
        boolean active,
        int unitsInStock,
        LocalDateTime dateCreated,
        LocalDateTime lastUpdated,
        Long categoryId
) {}
