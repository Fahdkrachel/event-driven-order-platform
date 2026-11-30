package com.fahdkrachel.customer.command;

import com.fahdkrachel.kafkapublisher.KafkaDomainEventPublisher;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.Import;

@SpringBootApplication
@EntityScan(basePackages = {"com.fahdkrachel.customer", "org.axonframework.eventhandling.tokenstore.jpa"})
@Import(KafkaDomainEventPublisher.class)
public class CustomerCommandApplication {

    public static void main(String[] args) {
        SpringApplication.run(CustomerCommandApplication.class, args);
    }
}
