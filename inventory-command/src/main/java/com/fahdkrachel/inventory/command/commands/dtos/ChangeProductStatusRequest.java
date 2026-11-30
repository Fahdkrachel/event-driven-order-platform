package com.fahdkrachel.inventory.command.commands.dtos;

import com.fahdkrachel.commonapi.enumirations.ProductStatus;
import jakarta.validation.constraints.NotNull;

public record ChangeProductStatusRequest(@NotNull ProductStatus status) { }
