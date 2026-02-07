package com.deliora.model;

import jakarta.persistence.*;

@Entity
@Table(name = "restaurant")
public class Restaurant {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    
    @Column(nullable = false)
    private String name;
    
    private String image;
    
    private Double rating;
    
    private Integer eta;
    
    private String address;
    
    private String description;
    
    // Constructors
    public Restaurant() {
    }
    
    public Restaurant(Integer id, String name, String image, Double rating, Integer eta, String address, String description) {
        this.id = id;
        this.name = name;
        this.image = image;
        this.rating = rating;
        this.eta = eta;
        this.address = address;
        this.description = description;
    }
    
    // Getters and Setters
    public Integer getId() {
        return id;
    }
    
    public void setId(Integer id) {
        this.id = id;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getImage() {
        return image;
    }
    
    public void setImage(String image) {
        this.image = image;
    }
    
    public Double getRating() {
        return rating;
    }
    
    public void setRating(Double rating) {
        this.rating = rating;
    }
    
    public Integer getEta() {
        return eta;
    }
    
    public void setEta(Integer eta) {
        this.eta = eta;
    }
    
    public String getAddress() {
        return address;
    }
    
    public void setAddress(String address) {
        this.address = address;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
}