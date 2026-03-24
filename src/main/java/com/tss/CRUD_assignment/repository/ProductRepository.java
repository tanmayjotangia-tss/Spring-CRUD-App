package com.tss.CRUD_assignment.repository;

import com.tss.CRUD_assignment.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product,Long> {
}
