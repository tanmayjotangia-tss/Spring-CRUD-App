package com.tss.CRUD_assignment.service;

import com.tss.CRUD_assignment.dto.request.CustomerRequestDto;
import com.tss.CRUD_assignment.dto.response.CustomerResponseDto;
import com.tss.CRUD_assignment.entity.Customer;
import com.tss.CRUD_assignment.mapper.CustomerMapper;
import com.tss.CRUD_assignment.repository.CustomerRepository;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Data
@RequiredArgsConstructor
public class CustomerServiceImplementation implements CustomerService{
    private final CustomerRepository customerRepository;
    private final CustomerMapper customerMapper;
    @Override
    public CustomerResponseDto createCustomer(CustomerRequestDto customerRequestDto) {
        return customerMapper
                .toResponse(customerRepository
                        .save(customerMapper
                        .toEntity(customerRequestDto))
        );
    }

    @Override
    public CustomerResponseDto getCustomerById(Long customerId) {
        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new RuntimeException("Customer not found"));

        return customerMapper
                .toResponse(customer);
    }

    @Override
    public List<CustomerResponseDto> getAllCustomers() {
        return customerMapper
                .toResponseList(customerRepository.findAll());
    }

    @Override
    public CustomerResponseDto updateCustomer(Long customerId, CustomerRequestDto customerRequestDto) {
        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new RuntimeException("Customer not found"));

        customer.setName(customerRequestDto.getName());
        customer.setAddress(customerRequestDto.getAddress());
        customer.setEmail(customerRequestDto.getEmail());
        customer.setPhone(customerRequestDto.getPhone());
        return customerMapper
                .toResponse(customerRepository.save(customer));
    }

    @Override
    public void deleteCustomerById(Long customerId) {
        customerRepository.deleteById(customerId);
    }
}
