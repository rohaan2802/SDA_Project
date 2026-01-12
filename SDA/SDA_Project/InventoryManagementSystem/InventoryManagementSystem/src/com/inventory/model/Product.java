// Product.java
package com.inventory.model;

public class Product {
    private String productId;
    private String productName;
    private String category;
    private double price;
    private int stock;
    private String vendor;
    private String expiryDate;
    
    // Constructors, getters, and setters
    public Product() {}
    
    public Product(String productId, String productName, String category, 
                   double price, int stock, String vendor, String expiryDate) {
        this.productId = productId;
        this.productName = productName;
        this.category = category;
        this.price = price;
        this.stock = stock;
        this.vendor = vendor;
        this.expiryDate = expiryDate;
    }
    
    // Getters and Setters (Generate using NetBeans: Right-click → Insert Code → Getter and Setter)
    public String getProductId() { return productId; }
    public void setProductId(String productId) { this.productId = productId; }
    
    public String getProductName() { return productName; }
    public void setProductName(String productName) { this.productName = productName; }
    
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    
    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }
    
    public String getVendor() { return vendor; }
    public void setVendor(String vendor) { this.vendor = vendor; }
    
    public String getExpiryDate() { return expiryDate; }
    public void setExpiryDate(String expiryDate) { this.expiryDate = expiryDate; }
}