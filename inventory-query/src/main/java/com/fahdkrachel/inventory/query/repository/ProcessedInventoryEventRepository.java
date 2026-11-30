package com.fahdkrachel.inventory.query.repository;

import com.fahdkrachel.inventory.query.entity.ProcessedInventoryEvent;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProcessedInventoryEventRepository extends JpaRepository<ProcessedInventoryEvent, String> { }
