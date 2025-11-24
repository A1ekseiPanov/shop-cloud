package ru.panov.productservice.dto;

import java.math.BigDecimal;

public record ProductFilter(
        String title,
        BigDecimal minPrice,
        BigDecimal maxPrice,
        String details) {
}