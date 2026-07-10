package com.inventory.service;

import com.inventory.model.Product;
import com.inventory.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;
    @Autowired
    private JdbcTemplate jdbcTemplate;
    // Save Product
    public Product saveProduct(Product product) {
        return productRepository.save(product);
    }

    // Get All Products
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    // Get Product by ID
    public Product getProductById(Long id) {
        return productRepository.findById(id).orElse(null);
    }

    // Delete Product
    public void deleteProduct(Long id) {

        productRepository.deleteById(id);

        if (productRepository.count() == 0) {

            jdbcTemplate.execute("ALTER TABLE products AUTO_INCREMENT = 1");

        }
    }

    // Search Product
    public List<Product> searchProduct(String keyword) {
        return productRepository.findByProductNameContainingIgnoreCase(keyword);
    }

}