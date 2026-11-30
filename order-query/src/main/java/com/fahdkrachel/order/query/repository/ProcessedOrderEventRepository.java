package com.fahdkrachel.order.query.repository;

import com.fahdkrachel.order.query.entity.ProcessedOrderEvent;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProcessedOrderEventRepository extends JpaRepository<ProcessedOrderEvent, String> { }
