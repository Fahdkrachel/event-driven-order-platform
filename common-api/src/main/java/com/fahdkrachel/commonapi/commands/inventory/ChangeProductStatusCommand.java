package com.fahdkrachel.commonapi.commands.inventory;

import com.fahdkrachel.commonapi.enumirations.ProductStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public class ChangeProductStatusCommand {
    @TargetAggregateIdentifier
    private String productId;
    private ProductStatus status;
}
