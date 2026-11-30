package com.fahdkrachel.order.query.repository;

import com.fahdkrachel.order.query.entity.OrderLine;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderLineRepository extends JpaRepository<OrderLine, String> { }
