package com.fahdkrachel.inventory.query.repository;

import com.fahdkrachel.inventory.query.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, String> { }
