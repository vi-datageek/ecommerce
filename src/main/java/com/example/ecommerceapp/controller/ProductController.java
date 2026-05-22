package com.example.ecommerceapp.controller;

import com.example.ecommerceapp.entity.Product;
import com.example.ecommerceapp.service.ProductService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(
            ProductService productService) {

        this.productService = productService;
    }

    @PostMapping("/create")
    public Product createProduct(
            @RequestBody Product product) {

        return productService.createProduct(product);
    }

    @GetMapping("/get/all")
    public List<Product> getAllProducts() {

        return productService.getAllProducts();
    }

    @GetMapping("/get/{productId}")
    public Product getProductById(
            @PathVariable Long productId) {

        return productService
                .getProductById(productId);
    }

    @PutMapping("/update/{productId}")
    public Product updateProduct(
            @PathVariable Long productId,
            @RequestBody Product product) {

        return productService
                .updateProduct(productId, product);
    }

    @PatchMapping("/update/{productId}/stock")
    public Product updateStock(
            @PathVariable Long productId,
            @RequestParam Integer stock) {

        return productService
                .updateStock(productId, stock);
    }

    @PatchMapping("/disable/{productId}")
    public Product disableProduct(
            @PathVariable Long productId) {

        return productService
                .disableProduct(productId);
    }

    @DeleteMapping("/delete/{productId}")
    public String deleteProduct(
            @PathVariable Long productId) {

        productService.deleteProduct(productId);

        return "Product deleted successfully";
    }

}