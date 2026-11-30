package com.fahdkrachel.commonapi.events.customer;

public record CustomerUpdatedEvent(
        String customerId,
        String name,
        String address,
        String email,
        String phone) {
}
