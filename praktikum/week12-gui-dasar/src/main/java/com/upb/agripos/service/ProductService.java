package com.upb.agripos.service;

import com.upb.agripos.dao.ProductDAO;
import com.upb.agripos.model.Product;
import java.util.List;

public class ProductService {
    private final ProductDAO productDAO;
    
    public ProductService(ProductDAO productDAO) {
        this.productDAO = productDAO;
    }
    
    public boolean addProduct(Product product) throws IllegalArgumentException {
        // Validasi input
        validateProduct(product);
        
        // Cek apakah kode sudah ada
        if (productDAO.isCodeExists(product.getCode())) {
            throw new IllegalArgumentException("Kode produk sudah ada: " + product.getCode());
        }
        
        return productDAO.insert(product);
    }
    
    public boolean updateProduct(Product product) throws IllegalArgumentException {
        validateProduct(product);
        return productDAO.update(product);
    }
    
    public boolean deleteProduct(String code) {
        return productDAO.delete(code);
    }
    
    public Product getProductByCode(String code) {
        return productDAO.findByCode(code);
    }
    
    public List<Product> getAllProducts() {
        return productDAO.findAll();
    }
    
    private void validateProduct(Product product) throws IllegalArgumentException {
        if (product.getCode() == null || product.getCode().trim().isEmpty()) {
            throw new IllegalArgumentException("Kode produk tidak boleh kosong");
        }
        if (product.getName() == null || product.getName().trim().isEmpty()) {
            throw new IllegalArgumentException("Nama produk tidak boleh kosong");
        }
        if (product.getPrice() <= 0) {
            throw new IllegalArgumentException("Harga harus lebih dari 0");
        }
        if (product.getStock() < 0) {
            throw new IllegalArgumentException("Stok tidak boleh negatif");
        }
    }
    
    public boolean isCodeExists(String code) {
        return productDAO.isCodeExists(code);
    }
}