package ru.panov.productservice.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import ru.panov.productservice.dto.ProductFilter;
import ru.panov.productservice.dto.ProductRequestDto;
import ru.panov.productservice.entity.Product;
import ru.panov.productservice.mapper.ProductMapper;
import ru.panov.productservice.repository.ProductRepository;
import ru.panov.productservice.repository.querydsl.QPredicates;

import java.util.List;
import java.util.NoSuchElementException;

import static ru.panov.productservice.entity.QProduct.product;

@Slf4j
@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {
    private final ProductRepository productRepository;

    @Override
    public Page<Product> findAllProducts(ProductFilter filter, Pageable pageable) {
        var predicate = QPredicates.builder()
                .and(filter.title(), product.title::containsIgnoreCase)
                .and(filter.details(), product.details::containsIgnoreCase)
                .and(filter.minPrice(), product.price::goe)
                .and(filter.maxPrice(), product.price::loe)
                .buildAnd();
        if (predicate == null) {
            return productRepository.findAll(pageable);
        }

        return productRepository.findAll(predicate, pageable);
    }

    @Override
    public Page<Product> findAllProducts(ProductFilter filter, int page, int size, String sortBy, String sortDir) {
        Sort.Direction direction = sortDir.equalsIgnoreCase("desc") ? Sort.Direction.DESC : Sort.Direction.ASC;
        Pageable pageable = PageRequest.of(page, size, Sort.by(direction, sortBy));

        return findAllProducts(filter, pageable);
    }

    @Override
    public Iterable<Product> findAllProducts(ProductFilter filter) {
        return List.of();
    }


    @Override
    public Iterable<Product> findAllProducts() {
        return productRepository.findAll();
    }

    @Override
    @Transactional
    public Product createProduct(ProductRequestDto productRequestDto) {
        var createdProduct = this.productRepository.save(ProductMapper.toProduct(productRequestDto));
        log.info("Product created: {}", createdProduct);
        return createdProduct;
    }

    @Override
    public Product findProduct(long productId) {
        if (productId <= 0) {
            throw new IllegalArgumentException("Product ID must be positive");
        }
        return this.productRepository.findById(productId)
                .orElseThrow(() -> new NoSuchElementException("errors.product.not_found"));
    }

    @Override
    @Transactional
    public void updateProduct(long productId, ProductRequestDto productRequestDto) {
        if (productId <= 0) {
            throw new IllegalArgumentException("Product ID must be positive");
        }

        this.productRepository.findById(productId)
                .ifPresentOrElse(product -> {
                    product.setTitle(productRequestDto.title());
                    product.setDetails(productRequestDto.details());
                    product.setPrice(productRequestDto.price());
                }, () -> {
                    throw new NoSuchElementException("errors.product.not_found");
                });
    }

    @Override
    @Transactional
    public void deleteProduct(long id) {
        if (id <= 0) {
            throw new IllegalArgumentException("Product ID must be positive");
        }
        this.productRepository.deleteById(id);
    }
}