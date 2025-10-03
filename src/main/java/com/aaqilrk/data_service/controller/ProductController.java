package com.aaqilrk.data_service.controller;

import com.aaqilrk.data_service.dto.ProductDTO;
import com.aaqilrk.data_service.service.ProductCacheService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    private final ProductCacheService productCacheService;

    public ProductController(ProductCacheService productCacheService) {
        this.productCacheService = productCacheService;
    }

    @GetMapping
    public List<ProductDTO> getAllProducts() {
        return productCacheService.getAllProducts();
    }

    @GetMapping("/{id}")
    public ProductDTO getProductById(@PathVariable Long id) {
        return productCacheService.getProductById(id);
    }
}
