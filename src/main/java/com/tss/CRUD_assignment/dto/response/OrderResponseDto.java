package com.tss.CRUD_assignment.dto.response;

import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@RequiredArgsConstructor
public class OrderResponseDto {
    public Long id;
    public String status;
    public Double totalAmount;
    public Long customerId;
}
