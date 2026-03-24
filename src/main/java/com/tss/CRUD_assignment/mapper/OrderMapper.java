package com.tss.CRUD_assignment.mapper;

import com.tss.CRUD_assignment.dto.response.OrderResponseDto;
import com.tss.CRUD_assignment.entity.Order;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface OrderMapper {

    @Mapping(source = "customer.id", target = "customerId")
    OrderResponseDto toResponse(Order order);

    List<OrderResponseDto> toResponseList(List<Order> orders);
}
