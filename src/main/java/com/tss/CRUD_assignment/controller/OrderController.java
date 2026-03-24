package com.tss.CRUD_assignment.controller;

import com.tss.CRUD_assignment.dto.request.OrderItemRequestDto;
import com.tss.CRUD_assignment.dto.request.OrderRequestDto;
import com.tss.CRUD_assignment.dto.response.OrderResponseDto;
import com.tss.CRUD_assignment.dto.response.ProductResponseDto;
import com.tss.CRUD_assignment.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/crudapp")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping("/orders")
    public OrderResponseDto create(@RequestBody OrderRequestDto orderRequestDto) {
        return orderService.createOrder(orderRequestDto);
    }

    @GetMapping("/orders/{id}")
    public OrderResponseDto get(@PathVariable Long orderId) {
        return orderService.getOrderById(orderId);
    }

    @GetMapping("/orders")
    public List<OrderResponseDto> getAll() {
        return orderService.getAllOrders();
    }

    @PutMapping("/orders/{id}")
    public OrderResponseDto update(@PathVariable Long orderId,
                                @RequestBody OrderRequestDto orderRequestDto) {
        return orderService.updateOrder(orderId, orderRequestDto);
    }

    @DeleteMapping("/orders/{id}")
    public void delete(@PathVariable Long orderId) {
        orderService.deleteOrderById(orderId);
    }

    @GetMapping("/orders/customer/{customerId}")
    public List<OrderResponseDto> getByCustomer(@PathVariable Long customerId) {
        return orderService.getOrdersByCustomerId(customerId);
    }

    @PostMapping("/orders/{orderId}/add-product")
    public void addProduct(@PathVariable Long orderId,
                           @RequestBody OrderItemRequestDto orderItemRequestDto) {
        orderService.addProductToOrder(orderId, orderItemRequestDto);
    }

    @DeleteMapping("/orders/{orderId}/remove-product/{productId}")
    public void removeProduct(@PathVariable Long orderId,
                              @PathVariable Long productId) {
        orderService.removeProductFromOrder(orderId, productId);
    }

    @GetMapping("/orders/{orderId}/products")
    public List<ProductResponseDto> getProducts(@PathVariable Long orderId) {
        return orderService.getProductsByOrderId(orderId);
    }
}
