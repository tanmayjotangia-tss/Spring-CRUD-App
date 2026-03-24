package com.tss.CRUD_assignment.controller;

import com.tss.CRUD_assignment.dto.request.CustomerRequestDto;
import com.tss.CRUD_assignment.dto.response.CustomerResponseDto;
import com.tss.CRUD_assignment.service.CustomerService;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/crudapp")
@Data
@RequiredArgsConstructor
public class CustomerController {
    private final CustomerService customerService;

    @PostMapping
    public CustomerResponseDto create(@RequestBody CustomerRequestDto customerRequestDto) {
        return customerService.createCustomer(customerRequestDto);
    }

    @GetMapping("/customers/{id}")
    public CustomerResponseDto get(@PathVariable Long id) {
        return customerService.getCustomerById(id);
    }

    @GetMapping("/customers")
    public List<CustomerResponseDto> getAll() {
        return customerService.getAllCustomers();
    }
    @PostMapping("/customers/{id}")
    public CustomerResponseDto update(@PathVariable Long customerId, @RequestBody CustomerRequestDto customerRequestDto) {
        return customerService.updateCustomer(customerId, customerRequestDto);
    }

    @DeleteMapping("/customers/{id}")
    public void delete(@PathVariable Long productId) {
        customerService.deleteCustomerById(productId);
    }
}
