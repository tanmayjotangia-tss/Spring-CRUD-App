package com.tss.CRUD_assignment.service;

import com.tss.CRUD_assignment.dto.request.OrderItemRequestDto;
import com.tss.CRUD_assignment.dto.request.OrderRequestDto;
import com.tss.CRUD_assignment.dto.response.OrderResponseDto;
import com.tss.CRUD_assignment.dto.response.ProductResponseDto;

import java.util.List;

public interface OrderService {
    OrderResponseDto createOrder(OrderRequestDto orderRequestDto);
    OrderResponseDto getOrderById(Long orderId);
    List<OrderResponseDto> getAllOrders();
    OrderResponseDto updateOrder(Long orderId,OrderRequestDto orderRequestDto);
    void deleteOrderById(Long orderId);
    List<OrderResponseDto> getOrdersByCustomerId(Long customerId);
    void addProductToOrder(Long orderId, OrderItemRequestDto orderItemRequestDto);
    void removeProductFromOrder(Long orderId, Long productId);
    List<ProductResponseDto> getProductsByOrderId(Long orderId);
}
