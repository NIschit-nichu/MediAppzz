package com.example.doctorapp.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "doctors")
public class Doctor {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String specialization;

    private Double rating;

    private String imageUrl;     // for profile image in UI

    @Column(length = 1000)
    private String description;

    private String email;        // doctor email for admin to notify

    public Doctor() {}

    public Doctor(String name, String specialization, Double rating,
                  String imageUrl, String description, String email) {
        this.name = name;
        this.specialization = specialization;
        this.rating = rating;
        this.imageUrl = imageUrl;
        this.description = description;
        this.email = email;
    }

    // getters + setters

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getSpecialization() { return specialization; }
    public void setSpecialization(String specialization) { this.specialization = specialization; }

    public Double getRating() { return rating; }
    public void setRating(Double rating) { this.rating = rating; }

    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}
