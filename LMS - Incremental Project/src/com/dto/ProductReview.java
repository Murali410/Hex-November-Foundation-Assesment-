package com.dto;

public record ProductReview(
        long productId,
        String ProductName,
        int rating,
        String review
) {
}
