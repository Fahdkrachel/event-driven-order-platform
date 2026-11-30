package com.fahdkrachel.commonapi.events.inventory;

public record CategoryCreatedEvent(
        String categoryId,
        String name,
        String description) {
}
