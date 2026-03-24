package com.tss.CRUD_assignment.service;

import com.tss.CRUD_assignment.dto.request.OrderItemRequestDto;
import com.tss.CRUD_assignment.dto.request.OrderRequestDto;
import com.tss.CRUD_assignment.dto.response.OrderResponseDto;
import com.tss.CRUD_assignment.dto.response.ProductResponseDto;
import com.tss.CRUD_assignment.entity.Customer;
import com.tss.CRUD_assignment.entity.Order;
import com.tss.CRUD_assignment.entity.OrderItem;
import com.tss.CRUD_assignment.entity.Product;
import com.tss.CRUD_assignment.mapper.OrderMapper;
import com.tss.CRUD_assignment.mapper.ProductMapper;
import com.tss.CRUD_assignment.repository.CustomerRepository;
import com.tss.CRUD_assignment.repository.OrderItemRepository;
import com.tss.CRUD_assignment.repository.OrderRepository;
import com.tss.CRUD_assignment.repository.ProductRepository;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Data
@RequiredArgsConstructor
public class OrderServiceImplementation implements OrderService{
    private final OrderRepository orderRepository;
    private final CustomerRepository customerRepository;
    private final ProductRepository productRepository;
    private final OrderItemRepository orderItemRepository;
    private final OrderMapper orderMapper;
    private final ProductMapper productMapper;

    @Override
    public OrderResponseDto createOrder(OrderRequestDto orderRequestDto) {
        Customer customer = customerRepository.findById(orderRequestDto.customerId)
                .orElseThrow(() -> new RuntimeException("Customer not found"));

        Order order = new Order();
        order.setCustomer(customer);
        order.setOrderDate(LocalDateTime.now());
        order.setOrderStatus(orderRequestDto.status);
        order.setOrderPrice(0.0);

        orderRepository.save(order);
        return orderMapper.toResponse(order);
    }

    @Override
    public OrderResponseDto getOrderById(Long orderId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        return orderMapper.toResponse(order);
    }

    @Override
    public List<OrderResponseDto> getAllOrders() {
        return orderMapper.toResponseList(orderRepository.findAll());
    }

    @Override
    public OrderResponseDto updateOrder(Long orderId, OrderRequestDto orderRequestDto) {
        Order  order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        order.setOrderStatus(orderRequestDto.status);
        orderRepository.save(order);
        return orderMapper.toResponse(order);
    }

    @Override
    public void deleteOrderById(Long orderId) {
        orderRepository.deleteById(orderId);
    }

    @Override
    public List<OrderResponseDto> getOrdersByCustomerId(Long customerId) {
        return orderMapper.toResponseList(orderRepository.findByCustomerId(customerId));
    }

    @Override
    public void addProductToOrder(Long orderId, OrderItemRequestDto orderItemRequestDto) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));
        Product product = productRepository.findById(orderItemRequestDto.productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        OrderItem orderItem = new OrderItem();
        orderItem.setOrder(order);
        orderItem.setProduct(product);
        orderItem.setQuantity(orderItemRequestDto.quantity);
        orderItem.setPriceAtPurchase(orderItem.getPriceAtPurchase());
        orderItemRepository.save(orderItem);

        order.setOrderPrice(order.getOrderPrice() +
                (orderItemRequestDto.quantity * product.getProductPrice()));

        orderRepository.save(order);
    }

    @Override
    public void removeProductFromOrder(Long orderId, Long productId) {
        OrderItem  orderItem = orderItemRepository.findByOrderId(orderId)
                .stream()
                .filter(i -> i.getProduct().getProductId().equals(productId))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Order Item not found"));

        Order order = orderItem.getOrder();
        order.setOrderPrice(order.getOrderPrice()  -
                (orderItem.getQuantity() * orderItem.getPriceAtPurchase()));

        orderItemRepository.delete(orderItem);
        orderRepository.save(order);
    }

    @Override
    public List<ProductResponseDto> getProductsByOrderId(Long orderId) {
        List<OrderItem> items = orderItemRepository.findByOrderId(orderId);
        return items.stream()
                .map(OrderItem::getProduct)
                .map(productMapper::toResponse)
                .toList();
    }
}
