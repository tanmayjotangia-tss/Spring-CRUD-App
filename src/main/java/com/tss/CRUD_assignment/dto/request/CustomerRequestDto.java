package com.tss.CRUD_assignment.dto.request;

import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@RequiredArgsConstructor
public class CustomerRequestDto {
    public String name;
    public String email;
    public String phone;
    public String address;
}
