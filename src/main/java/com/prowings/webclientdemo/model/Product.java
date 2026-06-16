package com.prowings.webclientdemo.model;

public record Product(
        Long id,
        String title,
        Double price,
        String availabilityStatus,
        String brand,
        String description) {
}
