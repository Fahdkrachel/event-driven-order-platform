package com.fahdkrachel.inventory.query.querys;

import com.fahdkrachel.commonapi.enumirations.ProductStatus;

public record CountProductsQuery(String categoryId, ProductStatus status) { }
