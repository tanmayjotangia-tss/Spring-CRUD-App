package com.tss.CRUD_assignment.mapper;

import com.tss.CRUD_assignment.dto.request.CustomerRequestDto;
import com.tss.CRUD_assignment.dto.response.CustomerResponseDto;
import com.tss.CRUD_assignment.entity.Customer;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CustomerMapper {
    Customer toEntity(CustomerRequestDto request);

    CustomerResponseDto toResponse(Customer customer);

    List<CustomerResponseDto> toResponseList(List<Customer> customers);
}
