package com.sujith.shop.product;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

@Entity
@Table(name = "products")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Title is required")
    @Size(max = 150, message = "Title can be at most 150 characters")
    private String title;

    @NotNull(message = "Price is required")
    @Positive(message = "Price must be greater than zero")
    @Digits(integer = 8, fraction = 2, message = "Price can have at most 2 decimals")
    @Column(precision = 10, scale = 2)
    private BigDecimal price;

    @Size(max = 1000, message = "Description is too long")
    @Column(length = 1000)
    private String description;

    @Size(max = 100, message = "Category is too long")
    private String category;

    @Size(max = 500, message = "Image URL is too long")
    @Column(length = 500)
    private String image;

    @Embedded
    private Rating rating;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public String getImage() { return image; }
    public void setImage(String image) { this.image = image; }
    public Rating getRating() { return rating; }
    public void setRating(Rating rating) { this.rating = rating; }
}
