package com.tss.CRUD_assignment.service;

import com.tss.CRUD_assignment.dto.request.ProductRequestDto;
import com.tss.CRUD_assignment.dto.response.ProductResponseDto;

import java.util.List;

public interface ProductService {
    ProductResponseDto createProduct(ProductRequestDto productRequestDto);
    ProductResponseDto getProductById(Long productId);
    List<ProductResponseDto> getAllProducts();
    ProductResponseDto updateProduct(Long productId, ProductRequestDto productRequestDto);
    void deleteProductById(Long productId);

}
