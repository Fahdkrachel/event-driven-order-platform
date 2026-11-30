package com.fahdkrachel.order.query.querys;

public record GetOrdersQuery(String customerId, int page, int size) { }
