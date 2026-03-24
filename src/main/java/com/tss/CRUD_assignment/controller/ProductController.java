package com.tss.CRUD_assignment.controller;

import com.tss.CRUD_assignment.dto.request.ProductRequestDto;
import com.tss.CRUD_assignment.dto.response.ProductResponseDto;
import com.tss.CRUD_assignment.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/crudapp")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @PostMapping("/products")
    public ProductResponseDto create(@RequestBody ProductRequestDto productRequestDto) {
        return productService.createProduct(productRequestDto);
    }

    @GetMapping("/products/{id}")
    public ProductResponseDto get(@PathVariable Long productId) {
        return productService.getProductById(productId);
    }

    @GetMapping("/products")
    public List<ProductResponseDto> getAll() {
        return productService.getAllProducts();
    }

    @PutMapping("/products/{id}")
    public ProductResponseDto update(@PathVariable Long productId,
                                  @RequestBody ProductRequestDto productRequestDto) {
        return productService.updateProduct(productId, productRequestDto);
    }

    @DeleteMapping("/products/{id}")
    public void delete(@PathVariable Long productId) {
        productService.deleteProductById(productId);
    }
}
