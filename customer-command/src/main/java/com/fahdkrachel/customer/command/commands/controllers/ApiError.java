package com.fahdkrachel.customer.command.commands.controllers;

import java.time.Instant;

public record ApiError(String code, String message, Instant timestamp) {
}
