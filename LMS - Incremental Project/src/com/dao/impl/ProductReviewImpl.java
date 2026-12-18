package com.dao.impl;

import com.dao.ProductReview;
import com.repository.ProductReviewRepository;

import java.util.List;

public class ProductReviewImpl implements ProductReview {
    ProductReviewRepository repo=new ProductReviewRepository();
    @Override
    public List<com.dto.ProductReview> getProductReview(int id) {
       return repo.getProductReview(id);
    }
}
