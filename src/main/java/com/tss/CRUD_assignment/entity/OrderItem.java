package com.tss.CRUD_assignment.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@Entity
@Data
@RequiredArgsConstructor
@Table(name = "order_items")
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
