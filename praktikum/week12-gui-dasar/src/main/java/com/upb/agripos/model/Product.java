package com.upb.agripos.model;

import javafx.beans.property.*;

public class Product {
    private final StringProperty code;
    private final StringProperty name;
    private final DoubleProperty price;
    private final IntegerProperty stock;
    
    // Constructor default untuk JavaFX binding
    public Product() {
        this(null, null, 0, 0);
    }
    
    // Constructor dengan parameter
    public Product(String code, String name, double price, int stock) {
        this.code = new SimpleStringProperty(code);
        this.name = new SimpleStringProperty(name);
        this.price = new SimpleDoubleProperty(price);
        this.stock = new SimpleIntegerProperty(stock);
    }
    
    // Property getters untuk JavaFX binding
    public StringProperty codeProperty() { return code; }
    public StringProperty nameProperty() { return name; }
    public DoubleProperty priceProperty() { return price; }
    public IntegerProperty stockProperty() { return stock; }
    
    // Regular getters
    public String getCode() { return code.get(); }
    public String getName() { return name.get(); }
    public double getPrice() { return price.get(); }
    public int getStock() { return stock.get(); }
    
    // Setters
    public void setCode(String code) { this.code.set(code); }
    public void setName(String name) { this.name.set(name); }
    public void setPrice(double price) { this.price.set(price); }
    public void setStock(int stock) { this.stock.set(stock); }
    
    @Override
    public String toString() {
        return String.format("%s - %s (Rp %.2f, Stok: %d)", 
            getCode(), getName(), getPrice(), getStock());
    }
}