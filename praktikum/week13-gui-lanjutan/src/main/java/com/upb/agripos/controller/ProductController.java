package com.upb.agripos.controller;

import com.upb.agripos.model.Product;
import com.upb.agripos.service.ProductService;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import java.util.List;

public class ProductController {
    private final ProductService productService;
    private final ObservableList<Product> productList;
    
    public ProductController(ProductService productService) {
        this.productService = productService;
        this.productList = FXCollections.observableArrayList();
        loadProducts();
    }
    
    private void loadProducts() {
        productList.clear();
        productList.addAll(productService.getAllProducts());
    }
    
    public ObservableList<Product> getProductList() {
        return productList;
    }
    
    public String addProduct(String code, String name, double price, int stock) {
        try {
            Product product = new Product(code, name, price, stock);
            boolean success = productService.addProduct(product);
            
            if (success) {
                loadProducts(); // Reload from database to update the list
                return "Produk berhasil ditambahkan";
            } else {
                return "Gagal menambahkan produk";
            }
        } catch (IllegalArgumentException e) {
            return "Error: " + e.getMessage();
        }
    }
    
    public String updateProduct(String code, String name, double price, int stock) {
        try {
            Product product = new Product(code, name, price, stock);
            boolean success = productService.updateProduct(product);
            
            if (success) {
                loadProducts();
                return "Produk berhasil diperbarui";
            } else {
                return "Gagal memperbarui produk";
            }
        } catch (IllegalArgumentException e) {
            return "Error: " + e.getMessage();
        }
    }
    
    public String deleteProduct(String code) {
        try {
            boolean success = productService.deleteProduct(code);
            
            if (success) {
                loadProducts();
                return "Produk berhasil dihapus";
            } else {
                return "Gagal menghapus produk";
            }
        } catch (IllegalArgumentException e) {
            return "Error: " + e.getMessage();
        }
    }
    
    public Product getProductByCode(String code) {
        return productService.getProductByCode(code);
    }
    
    public void refreshData() {
        loadProducts();
    }
}