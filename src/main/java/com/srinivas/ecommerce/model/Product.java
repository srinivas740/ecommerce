package com.srinivas.ecommerce.model;

import jakarta.persistence.*;

@Entity
@Table(name="products")
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name="name")
    private String name;

    @Column(name="brand")
    private String brand;

    @Column(name="price")
    private double price;

    @Column(name="specs")
    private String specs;

    @Column(name="category")
    private int category;

    // getters setters
    public int getId(){return id;}
    public void setId(int id){this.id=id;}

    public String getName(){return name;}
    public void setName(String name){this.name=name;}

    public String getBrand(){return brand;}
    public void setBrand(String brand){this.brand=brand;}

    public double getPrice(){return price;}
    public void setPrice(double price){this.price=price;}

    public String getSpecs(){return specs;}
    public void setSpecs(String specs){this.specs=specs;}

    public int getCategory(){return category;}
    public void setCategory(int category){this.category=category;}
}