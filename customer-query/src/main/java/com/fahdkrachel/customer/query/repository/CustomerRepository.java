package com.fahdkrachel.customer.query.repository;

import com.fahdkrachel.customer.query.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, String> {
}
