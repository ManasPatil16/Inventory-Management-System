package com.inventory.controller;

import com.inventory.model.Product;
import com.inventory.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class ProductController {

    @Autowired
    private ProductService productService;

    @GetMapping("/")
    public String home(Model model) {

        List<Product> products = productService.getAllProducts();

        // Total Products
        model.addAttribute("totalProducts", products.size());

        // Total Stock
        int totalStock = products.stream()
                .mapToInt(Product::getQuantity)
                .sum();

        model.addAttribute("totalStock", totalStock);

        // Unique Suppliers
        long supplierCount = products.stream()
                .map(Product::getSupplier)
                .distinct()
                .count();

        model.addAttribute("supplierCount", supplierCount);

        return "index";
    }

    @GetMapping("/add")
    public String addProductPage(Model model) {

        model.addAttribute("product", new Product());

        return "add-product";
    }

    @PostMapping("/save")
    public String saveProduct(@ModelAttribute Product product) {

        productService.saveProduct(product);

        return "redirect:/products";
    }

    @GetMapping("/products")
    public String viewProducts(Model model) {

        model.addAttribute("products",
                productService.getAllProducts());

        return "products";
    }

    // Edit Product

    @GetMapping("/edit/{id}")
    public String editProduct(@PathVariable Long id,
                              Model model) {

        model.addAttribute("product",
                productService.getProductById(id));

        return "edit-product";
    }

    // Update Product

    @PostMapping("/update")
    public String updateProduct(@ModelAttribute Product product) {

        productService.saveProduct(product);

        return "redirect:/products";
    }

    // Delete Product

    @GetMapping("/delete/{id}")
    public String deleteProduct(@PathVariable Long id) {

        productService.deleteProduct(id);

        return "redirect:/products";
    }

    // Search Product

    @GetMapping("/search")
    public String search(@RequestParam String keyword,
                         Model model) {

        model.addAttribute("products",
                productService.searchProduct(keyword));

        return "products";
    }

}