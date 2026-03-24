package com.tss.CRUD_assignment.mapper;

import com.tss.CRUD_assignment.dto.request.ProductRequestDto;
import com.tss.CRUD_assignment.dto.response.ProductResponseDto;
import com.tss.CRUD_assignment.entity.Product;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ProductMapper {

    Product toEntity(ProductRequestDto request);

    ProductResponseDto toResponse(Product product);

    List<ProductResponseDto> toResponseList(List<Product> products);
}
