package com.sriCode.sriCart.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

import java.util.List;

@Entity
@Table(name = "products")
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column(nullable = false)
    @NotBlank(message = "Name Field is Required")
    private String name;

    @Column(nullable = false)
    @NotNull(message = "Price Field is Required")
    @PositiveOrZero(message = "Value must be Zero or Greater than Zero")
    private Double price;

    @NotBlank(message = "Description Field is Required")
    private String description;

    private String category;

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    private Double ratings = 0.0;

    @NotBlank(message = "Seller Field is Required")
    private String seller;

    @NotNull(message = "Stock Field is Required")
    private Integer stock = 0;
    private Integer numOfReviews = 0;

    //Relationship between table
    @OneToMany(cascade = CascadeType.ALL , orphanRemoval = true)//For a single Product we can have Multiple Images so using OneToMany Relationship annonation
    @JoinColumn(name= "product_id")
    private List<ProductImage> images;

    @OneToMany(cascade = CascadeType.ALL , orphanRemoval = true)//For a single Product we can have Multiple Images so using OneToMany Relationship annonation
    @JoinColumn(name = "product_review")
    private List<ProductReview> reviews;

    public List<ProductReview> getReviews() {
        return reviews;
    }

    public void setReviews(List<ProductReview> reviews) {
        this.reviews = reviews;
    }

    public Product(Long id, String name, Double price, String description, String category, Double ratings, String seller, Integer stock ) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.description = description;
        this.category = category;
        this.ratings = ratings;
        this.seller = seller;
        this.stock = stock;
    }

    public Product() {
        super();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Double getRatings() {
        return ratings;
    }

    public void setRatings(Double ratings) {
        this.ratings = ratings;
    }

    public String getSeller() {
        return seller;
    }

    public void setSeller(String seller) {
        this.seller = seller;
    }

    public Integer getStock() {
        return stock;
    }

    public void setStock(Integer stock) {
        this.stock = stock;
    }

    public Integer getNumOfReviews() {
        return numOfReviews;
    }

    public void setNumOfReviews(Integer numOfReviews) {
        this.numOfReviews = numOfReviews;
    }
}
