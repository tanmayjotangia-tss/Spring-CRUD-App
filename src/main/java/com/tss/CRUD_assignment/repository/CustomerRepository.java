package com.tss.CRUD_assignment.repository;

import com.tss.CRUD_assignment.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer,Long> {
}
