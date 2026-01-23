package com.upb.agripos.dao;

import com.upb.agripos.model.Product;
import java.util.List;

public interface ProductDAO {
    // CRUD operations
    boolean insert(Product product);
    boolean update(Product product);
    boolean delete(String code);
    Product findByCode(String code);
    List<Product> findAll();
    
    // Validasi
    boolean isCodeExists(String code);
}