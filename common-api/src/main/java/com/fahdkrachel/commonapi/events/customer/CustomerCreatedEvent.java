package com.fahdkrachel.commonapi.events.customer;

public record CustomerCreatedEvent(
        String customerId,
        String name,
        String address,
        String email,
        String phone) {
}
