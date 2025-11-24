package ru.panov.productservice.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import ru.panov.productservice.dto.ProductFilter;
import ru.panov.productservice.dto.ProductRequestDto;
import ru.panov.productservice.entity.Product;

public interface ProductService {

    Page<Product> findAllProducts(ProductFilter filter, Pageable pageable);

    Page<Product> findAllProducts(ProductFilter filter, int page, int size, String sortBy, String sortDir);

    Iterable<Product> findAllProducts(ProductFilter filter);

    Iterable<Product> findAllProducts();

    Product createProduct(ProductRequestDto productRequestDto);

    Product findProduct(long productId);

    void updateProduct(long productId, ProductRequestDto productRequestDto);

    void deleteProduct(long productId);
}