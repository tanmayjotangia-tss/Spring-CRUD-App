package com.tss.CRUD_assignment.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@Entity
@Data
@RequiredArgsConstructor
public class OrderItem {
    @Id
    @GeneratedValue
    private Long id;

    private Integer quantity;
    private Double priceAtPurchase;

    @ManyToOne
    private Order order;

    @ManyToOne
    private Product product;
}
