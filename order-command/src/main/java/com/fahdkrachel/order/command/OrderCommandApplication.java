package com.fahdkrachel.order.command;

import com.fahdkrachel.kafkapublisher.KafkaDomainEventPublisher;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.Import;

@SpringBootApplication
@EntityScan(basePackages = {"com.fahdkrachel.order", "org.axonframework.eventhandling.tokenstore.jpa",
        "org.axonframework.modelling.saga.repository.jpa"})
@Import(KafkaDomainEventPublisher.class)
public class OrderCommandApplication {
    public static void main(String[] args) { SpringApplication.run(OrderCommandApplication.class, args); }
}
