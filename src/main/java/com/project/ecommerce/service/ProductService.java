package com.project.ecommerce.service;

import com.project.ecommerce.dto.ProductDto;
import com.project.ecommerce.dto.ProductImageDto;
import com.project.ecommerce.dto.ProductReviewDto;
import com.project.ecommerce.entity.Product;
import com.project.ecommerce.entity.ProductReview;
import com.project.ecommerce.repository.ProductRepository;
import com.project.ecommerce.repository.ProductReviewRepository;
import com.project.ecommerce.spec.ProductSpecification;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;


import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class ProductService {
    @Autowired
    private ProductRepository productRepository;


    @Autowired
    private ProductReviewRepository productReviewRepository;

    public Map<String, Object> getAllProducts(int page, int size){
        Pageable pageable= PageRequest.of(page,size);
        Page<Product> products=  productRepository.findAll(pageable);
        List<ProductDto>productDtos= products.stream().map(this::convertToDto).collect(Collectors.toList());
        Map<String,Object>response = new HashMap<>();
        response.put("products",productDtos);
        response.put("totalProducts",products.getTotalElements());
        return response;
    }

    public ProductDto convertToDto(Product product){
        ProductDto dto = new ProductDto();
        dto.setId(product.getId());
        dto.setName(product.getName());
        dto.setPrice(product.getPrice()); // Added missing price field
        dto.setDescription(product.getDescription());
        dto.setCategory(product.getCategory());
        dto.setRatings(product.getRatings());
        dto.setSeller(product.getSeller());
        dto.setStock(product.getStock());
        dto.setNumOfReviews(product.getNumOfReviews());

        // Fixed: Create ProductReviewDto instead of ProductReview
        List<ProductReviewDto>reviewDtos= product.getReviews().stream().map(review->{
            ProductReviewDto reviewDto = new ProductReviewDto(); // Changed to ProductReviewDto
            reviewDto.setProductId(review.getProduct().getId()); // Fixed: get product ID from review's product
            reviewDto.setComment(review.getComment());
            reviewDto.setRating(review.getRating());
            return reviewDto;
        }).collect(Collectors.toList());
        dto.setReviews(reviewDtos);

        // Fixed: Moved this code BEFORE the return statement
        List<ProductImageDto>imageDtos= product.getImages().stream().map(image->{
            ProductImageDto imageDto = new ProductImageDto(image.getUrl()); // Changed to ProductReviewDto
            return imageDto;
        }).collect(Collectors.toList());
        dto.setImages(imageDtos);

        return dto; // Single return statement at the end
    }
    public Product getProductById(Long id){
        return productRepository.findById(id).orElseThrow(()->new RuntimeException("Product Not Found"));
    }

    public List<Product> searchroducts(String category, Double minPrice, Double maxPrice, String keyword,Double ratings){
        Specification<Product>spec=Specification.where(ProductSpecification.hasCategory(category))
                .and(ProductSpecification.priceBetween(minPrice,maxPrice))
                .and(ProductSpecification.hasNameOrDescriptionLike(keyword))
                .and(ProductSpecification.ratingGreaterThan(ratings));


        return productRepository.findAll(spec);
    }

    public void addReview(ProductReviewDto reviewDto) {
        Product product=productRepository.findById(reviewDto.getProductId()).orElseThrow(()->new RuntimeException("Product Not Found"));
        ProductReview review=new ProductReview();
        review.setComment(reviewDto.getComment());
        review.setRating(reviewDto.getRating()); // Fixed: set rating from reviewDto, not from review itself
        review.setProduct(product);
        productReviewRepository.save(review);
    }
}