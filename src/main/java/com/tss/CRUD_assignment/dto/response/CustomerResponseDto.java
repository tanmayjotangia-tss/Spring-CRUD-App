package com.tss.CRUD_assignment.dto.response;

import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@RequiredArgsConstructor
public class CustomerResponseDto {
    public Long id;
    public String name;
    public String email;
}
