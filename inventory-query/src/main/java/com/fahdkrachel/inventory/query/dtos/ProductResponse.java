package com.fahdkrachel.inventory.query.dtos;

import com.fahdkrachel.commonapi.enumirations.ProductStatus;
import java.math.BigDecimal;

public record ProductResponse(String id, String name, BigDecimal price, int stock, ProductStatus status, String categoryId) { }
