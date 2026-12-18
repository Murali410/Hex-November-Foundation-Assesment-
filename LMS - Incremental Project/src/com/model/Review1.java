package com.model;

public class Review1 {
    private long id;
    private int rating;
    private String reviewText;
    private Product product;

    public Review1(long id, int rating, String reviewText, Product product) {
        this.id = id;
        this.rating = rating;
        this.reviewText = reviewText;
        this.product = product;
    }

    public Review1() {
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public int getRating() {
        return rating;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }

    public String getReviewText() {
        return reviewText;
    }

    public void setReviewText(String reviewText) {
        this.reviewText = reviewText;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    @Override
    public String toString() {
        return "Review1{" +
                "id=" + id +
                ", rating=" + rating +
                ", reviewText='" + reviewText + '\'' +
                ", product=" + product +
                '}';
    }
}
