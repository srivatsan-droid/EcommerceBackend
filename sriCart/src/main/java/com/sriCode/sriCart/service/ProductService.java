package com.sriCode.sriCart.service;

import com.sriCode.sriCart.dto.ProductDto;
import com.sriCode.sriCart.dto.ProductReviewDto;
import com.sriCode.sriCart.entity.Product;
import com.sriCode.sriCart.entity.ProductReview;
import com.sriCode.sriCart.repository.ProductRepository;
import com.sriCode.sriCart.repository.ProductReviewRepository;
import com.sriCode.sriCart.spec.ProductSpecification;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;   // ✅ Correct import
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

    public Map<String, Object> getAllProducts(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);   // ✅ No cast needed
        Page<Product> products = productRepository.findAll(pageable);
        List<ProductDto > productsDto = products.stream().map( this::convertToDto).collect(Collectors.toList());
        Map<String, Object> response = new HashMap<>();
        response.put("products", productsDto);
        response.put("totalProducts", products.getTotalElements());
        return response;
    }
    public ProductDto convertToDto(Product product) {
        ProductDto productDto = new ProductDto();
        productDto.setId(product.getId());
        productDto.setName(product.getName());
        productDto.setPrice(product.getPrice());
        productDto.setDescription(product.getDescription());
        productDto.setRatings(product.getRatings());
        productDto.setCategory(product.getCategory());
        productDto.setSeller(product.getSeller());
        productDto.setStock(product.getStock());
        productDto.setNumOfReviews(product.getNumOfReviews());

//        productDto.setReviews(product.getReviews());
        List<ProductReviewDto> reviewsDTo = product.getReviews() == null ?
                List.of() :
                product.getReviews().stream().map(review -> {
                    ProductReviewDto reviewDTo = new ProductReviewDto();
                    reviewDTo.setProductId(product.getId());
                    reviewDTo.setComment(review.getComment());
                    reviewDTo.setRating(review.getRating());
                    return reviewDTo;
                }).collect(Collectors.toList());

        productDto.setReviews(reviewsDTo);

        return productDto;
    }
    public Product getProductById(Long id) {
        return productRepository.findById(id).orElseThrow(() -> new RuntimeException("Product Not Found with the Id " +id));
    }
    public List<Product> searchProducts(String category, Double minPrice, Double maxPrice, String keyword , Double rating) {
        Specification<Product> spec =
                ProductSpecification.hasCategory(category)
                        .and(ProductSpecification.priceBetween(minPrice , maxPrice)
                                .and(ProductSpecification.hasNameOrDescriptionLike(keyword)
                                        .and(ProductSpecification.hasMinRating(rating)
                        )));
                ;
        return productRepository.findAll(spec);
    }

    public void addReview(ProductReviewDto reviewDto) {
        Product product = productRepository.findById(reviewDto.getProductId()).orElseThrow(() -> new RuntimeException("Product not found"));
        ProductReview review = new ProductReview();
        review.setComment(reviewDto.getComment());
        review.setRating(reviewDto.getRating());
        review.setProduct(product);
        productReviewRepository.save(review);
    }
}
