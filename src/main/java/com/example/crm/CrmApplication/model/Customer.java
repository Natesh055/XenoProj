package com.example.crm.CrmApplication.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;

@Document(collection = "customers")
public class Customer {

    @Id
    private String id;
    private String name;
    private String email;
    private Integer totalSpend;
    private Integer visitCount;
    private LocalDate lastPurchaseDate;

    public Customer() { }

    public Customer(String name, String email, Integer totalSpend, Integer visitCount, LocalDate lastPurchaseDate) {
        this.name = name;
        this.email = email;
        this.totalSpend = totalSpend;
        this.visitCount = visitCount;
        this.lastPurchaseDate = lastPurchaseDate;
    }

    public String getId() {
        return id;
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

    public Integer getTotalSpend() {
        return totalSpend;
    }

    public void setTotalSpend(Integer totalSpend) {
        this.totalSpend = totalSpend;
    }

    public Integer getVisitCount() {
        return visitCount;
    }

    public void setVisitCount(Integer visitCount) {
        this.visitCount = visitCount;
    }

    public LocalDate getLastPurchaseDate() {
        return lastPurchaseDate;
    }

    public void setLastPurchaseDate(LocalDate lastPurchaseDate) {
        this.lastPurchaseDate = lastPurchaseDate;
    }
}

