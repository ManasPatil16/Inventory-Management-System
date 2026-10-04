package com.inventory.inventorymanagement.Repository;

import com.inventory.inventorymanagement.Model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    // Search Product by Name
    List<Product> findByProductNameContainingIgnoreCase(String productName);
}
