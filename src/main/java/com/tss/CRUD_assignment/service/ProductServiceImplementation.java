package com.tss.CRUD_assignment.service;

import com.tss.CRUD_assignment.dto.request.ProductRequestDto;
import com.tss.CRUD_assignment.dto.response.ProductResponseDto;
import com.tss.CRUD_assignment.entity.Product;
import com.tss.CRUD_assignment.mapper.ProductMapper;
import com.tss.CRUD_assignment.repository.ProductRepository;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Data
@RequiredArgsConstructor
public class ProductServiceImplementation implements ProductService{
    private ProductRepository productRepository;
    private ProductMapper productMapper;

    @Override
    public ProductResponseDto createProduct(ProductRequestDto productRequestDto) {
        Product product = new Product();
        product.setProductName(productRequestDto.getProductName());
        product.setProductPrice(productRequestDto.getProductPrice());
        productRepository.save(product);

        return productMapper.toResponse(product);
    }

    @Override
    public ProductResponseDto getProductById(Long productId) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        return productMapper.toResponse(product);
    }

    @Override
    public List<ProductResponseDto> getAllProducts() {
        return productMapper.toResponseList(productRepository.findAll());
    }

    @Override
    public ProductResponseDto updateProduct(Long productId, ProductRequestDto productRequestDto) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        product.setProductName(productRequestDto.getProductName());
        product.setProductPrice(productRequestDto.getProductPrice());
        productRepository.save(product);
        return productMapper.toResponse(product);
    }

    @Override
    public void deleteProductById(Long productId) {
        productRepository.deleteById(productId);
    }
}
