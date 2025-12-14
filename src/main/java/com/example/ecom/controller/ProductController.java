package com.example.ecom.controller;

import com.example.ecom.model.Product;
import com.example.ecom.service.ProductService;
import com.example.ecom.dto.ProductDTO;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    // GET all products → return DTOs
    @GetMapping
    public List<ProductDTO> getAllProducts() {
        List<Product> products = productService.getAllProducts();
        return products.stream()
                .map(p -> new ProductDTO(
                        p.getId(),
                        p.getName(),
                        p.getDescription(),
                        p.getPrice(),
                        p.getStock(),
                        p.getImageUrl(),
                        p.getCategory() != null ? p.getCategory().getName() : null
                ))
                .collect(Collectors.toList());
    }

    // GET product by ID → return DTO
    @GetMapping("/{id}")
    public ProductDTO getProductById(@PathVariable Long id) {
        Product p = productService.getProductById(id);
        if (p == null) return null; // or throw 404
        return new ProductDTO(
                p.getId(),
                p.getName(),
                p.getDescription(),
                p.getPrice(),
                p.getStock(),
                p.getImageUrl(),
                p.getCategory() != null ? p.getCategory().getName() : null
        );
    }

    // POST create product → return DTO
    @PostMapping
    public ProductDTO createProduct(@RequestBody Product product) {
        Product saved = productService.saveProduct(product);
        return new ProductDTO(
                saved.getId(),
                saved.getName(),
                saved.getDescription(),
                saved.getPrice(),
                saved.getStock(),
                saved.getImageUrl(),
                saved.getCategory() != null ? saved.getCategory().getName() : null
        );
    }
}
