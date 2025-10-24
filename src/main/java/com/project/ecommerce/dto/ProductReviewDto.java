package com.project.ecommerce.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class ProductReviewDto {
    @NotNull(message = "Product Id is required")
    private Long productId;
    @NotBlank(message = "Comment cannot be Blank")
    private String comment;

    public ProductReviewDto() {
        super();;
    }

    public Double getRating() {
        return rating;
    }

    public void setRating(Double rating) {
        this.rating = rating;
    }

    public ProductReviewDto(Long productId, String comment, Double rating) {
        this.productId = productId;
        this.comment = comment;
        this.rating = rating;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public Long getProductId() {
        return productId;
    }

    public void setProductId(Long productId) {
        this.productId = productId;
    }
    @NotNull(message = "Rating is required")
    private Double rating;

    @Override
    public String toString() {
        return "ProductReviewDto{" +
                "productId=" + productId +
                ", comment='" + comment + '\'' +
                ", rating=" + rating +
                '}';
    }
}
