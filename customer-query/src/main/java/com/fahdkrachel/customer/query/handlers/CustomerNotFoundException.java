package com.fahdkrachel.customer.query.handlers;

public class CustomerNotFoundException extends RuntimeException {

    public CustomerNotFoundException(String customerId) {
        super("Customer " + customerId + " was not found.");
    }
}
