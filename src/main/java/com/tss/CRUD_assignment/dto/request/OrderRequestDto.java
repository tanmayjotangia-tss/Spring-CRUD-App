package com.tss.CRUD_assignment.dto.request;

import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@RequiredArgsConstructor
public class OrderRequestDto {
    public Long customerId;
    public String status;
}
