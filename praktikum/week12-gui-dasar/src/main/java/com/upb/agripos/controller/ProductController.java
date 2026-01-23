package com.upb.agripos.controller;

import com.upb.agripos.model.Product;
import com.upb.agripos.service.ProductService;
import java.util.List;

public class ProductController {
    private final ProductService productService;
    
    public ProductController(ProductService productService) {
        this.productService = productService;
    }
    
    public String addProduct(String code, String name, double price, int stock) {
        try {
            Product product = new Product(code, name, price, stock);
            boolean success = productService.addProduct(product);
            return success ? "Produk berhasil ditambahkan" : "Gagal menambahkan produk";
        } catch (IllegalArgumentException e) {
            return "Error: " + e.getMessage();
        }
    }
    
    public String updateProduct(String code, String name, double price, int stock) {
        try {
            Product product = new Product(code, name, price, stock);
            boolean success = productService.updateProduct(product);
            return success ? "Produk berhasil diperbarui" : "Gagal memperbarui produk";
        } catch (IllegalArgumentException e) {
            return "Error: " + e.getMessage();
        }
    }
    
    public String deleteProduct(String code) {
        boolean success = productService.deleteProduct(code);
        return success ? "Produk berhasil dihapus" : "Gagal menghapus produk";
    }
    
    public List<Product> getAllProducts() {
        return productService.getAllProducts();
    }
    
    public Product getProductByCode(String code) {
        return productService.getProductByCode(code);
    }
    
    public boolean isCodeExists(String code) {
        return productService.isCodeExists(code);
    }
}