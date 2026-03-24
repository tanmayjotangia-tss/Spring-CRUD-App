package com.tss.CRUD_assignment.dto.response;

import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@RequiredArgsConstructor
public class ProductResponseDto {
    public Long id;
    public String name;
    public Double price;
}
