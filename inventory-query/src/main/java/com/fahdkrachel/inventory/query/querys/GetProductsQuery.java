package com.fahdkrachel.inventory.query.querys;

import com.fahdkrachel.commonapi.enumirations.ProductStatus;

public record GetProductsQuery(String categoryId, ProductStatus status, int page, int size) { }
