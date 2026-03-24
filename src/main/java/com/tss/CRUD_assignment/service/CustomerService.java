package com.tss.CRUD_assignment.service;

import com.tss.CRUD_assignment.dto.request.CustomerRequestDto;
import com.tss.CRUD_assignment.dto.response.CustomerResponseDto;

import java.util.List;

public interface CustomerService {
     CustomerResponseDto createCustomer(CustomerRequestDto customerRequestDto);
    CustomerResponseDto getCustomerById(Long customerId);
    List<CustomerResponseDto> getAllCustomers();
    CustomerResponseDto updateCustomer(Long customerId, CustomerRequestDto customerRequestDto);
    void deleteCustomerById(Long customerId);
}
