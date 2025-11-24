package ru.panov.productservice.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;
import ru.panov.productservice.dto.PageResponse;
import ru.panov.productservice.dto.ProductFilter;
import ru.panov.productservice.dto.ProductRequestDto;
import ru.panov.productservice.entity.Product;
import ru.panov.productservice.service.ProductService;

import java.util.Map;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductRestController {

    private final ProductService productService;

    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public PageResponse<Product> findAll(ProductFilter filter, Pageable pageable) {
        Page<Product> page = productService.findAllProducts(filter, pageable);
        return PageResponse.of(page);
    }

    @GetMapping(value = "/{productId}", produces = MediaType.APPLICATION_JSON_VALUE)
    public Product findProduct(@PathVariable("productId") long productId) {
        return productService.findProduct(productId);
    }

    @PostMapping
    public ResponseEntity<?> createProduct(@Valid @RequestBody ProductRequestDto productRequestDto,
                                           UriComponentsBuilder uriComponentsBuilder) {

        Product product = this.productService.createProduct(productRequestDto);
        return ResponseEntity
                .created(uriComponentsBuilder
                        .replacePath("/api/products/{productId}")
                        .build(Map.of("productId", product.getId())))
                .body(product);
    }

    @PatchMapping("/{productId}")
    public ResponseEntity<?> updateProduct(@PathVariable("productId") long productId,
                                           @Valid @RequestBody ProductRequestDto productRequestDto) {

        this.productService.updateProduct(productId, productRequestDto);
        return ResponseEntity.noContent()
                .build();
    }

    @DeleteMapping("/{productId}")
    public ResponseEntity<Void> deleteProduct(@PathVariable("productId") long productId) {
        this.productService.deleteProduct(productId);
        return ResponseEntity.noContent()
                .build();
    }
}