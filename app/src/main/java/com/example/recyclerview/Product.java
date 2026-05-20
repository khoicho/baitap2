package com.example.recyclerview;

public class Product {
    private String name;
    private double price;
    private int imageId;
    private String description;

    public Product(String name, double price, int imageId, String description) {
        this.name = name;
        this.price = price;
        this.imageId = imageId;
        this.description = description;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getImageId() {
        return imageId;
    }

    public void setImageId(int imageId) {
        this.imageId = imageId;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
