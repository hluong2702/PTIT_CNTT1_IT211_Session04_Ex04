package org.example.ptit_cntt1_it211_session04_ex04.model;

public class Product {
    private String productId;
    private String name;
    private String category;
    private double price;
    private int stock;

    public Product() {}

    public Product(String productId, String name,
                   String category, double price, int stock) {
        this.productId = productId;
        this.name      = name;
        this.category  = category;
        this.price     = price;
        this.stock     = stock;
    }

    // Getters & Setters
    public String getProductId()                 { return productId; }
    public void setProductId(String productId)   { this.productId = productId; }

    public String getName()              { return name; }
    public void setName(String name)     { this.name = name; }

    public String getCategory()                  { return category; }
    public void setCategory(String category)     { this.category = category; }

    public double getPrice()               { return price; }
    public void setPrice(double price)     { this.price = price; }

    public int getStock()              { return stock; }
    public void setStock(int stock)    { this.stock = stock; }
}
