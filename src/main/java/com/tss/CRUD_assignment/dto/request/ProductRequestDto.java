package com.tss.CRUD_assignment.dto.request;

import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@RequiredArgsConstructor
public class ProductRequestDto {
    public String productName;
    public Double productPrice;
    public Integer productQuantity;
}
