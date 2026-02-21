package com.example.project_be.Model;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;

@Entity
@Table(name = "quote")
public class Quote {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String email;
    private String phone;

    
    private String requirement;

    private LocalDateTime createdDate;

    // ✅ Default constructor
    public Quote() {
    }

    // ✅ Correct constructor
    public Quote(Long id, String name, String email, String phone, String requirement) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.requirement = requirement;
    }

    // ✅ Auto-set date before save
    @PrePersist
    protected void onCreate() {
        this.createdDate = LocalDateTime.now();
    }

    // ✅ Getters & Setters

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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getRequirement() {
        return requirement;
    }

    public void setRequirement(String requirement) {
        this.requirement = requirement;
    }

    public LocalDateTime getCreatedDate() {
        return createdDate;
    }
}
