package ru.panov.productservice.mapper;

import ru.panov.productservice.dto.ProductRequestDto;
import ru.panov.productservice.entity.Product;

public final class ProductMapper {
    private ProductMapper() {
    }

    public static Product toProduct(ProductRequestDto productRequestDto) {
        return Product.builder()
                .title(productRequestDto.title())
                .price(productRequestDto.price())
                .details(productRequestDto.details())
                .build();
    }
}