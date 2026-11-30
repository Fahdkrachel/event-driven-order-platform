package com.fahdkrachel.customer.query.controller;

import java.time.Instant;

public record ApiError(String code, String message, Instant timestamp) {
}
