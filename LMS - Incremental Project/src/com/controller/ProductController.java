package com.controller;

import com.dao.ProductReview;
import com.dao.impl.ProductReviewImpl;

import java.util.List;

public class ProductController {
    ProductReview dao=new ProductReviewImpl();
    public List<com.dto.ProductReview> getProductReview(int id){
        return dao.getProductReview(id);
    }
}
