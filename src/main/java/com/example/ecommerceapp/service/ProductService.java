package com.example.ecommerceapp.service;

import com.example.ecommerceapp.entity.Product;
import com.example.ecommerceapp.exception.InvalidInputException;
import com.example.ecommerceapp.exception.ResourceNotFoundException;
import com.example.ecommerceapp.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {

        this.productRepository = productRepository;
    }

    public Product createProduct(Product product) {

        if (product.getPrice().compareTo(BigDecimal.ZERO) < 0) {

            throw new InvalidInputException("Price cannot be negative");
        }

        if (product.getStockAmount() < 0) {

            throw new InvalidInputException("Stock amount cannot be negative");
        }

        return productRepository.save(product);
    }

    public List<Product> getAllProducts() {

        return productRepository.findAll();
    }

    public Product getProductById(Long productId) {

        return productRepository.findById(productId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Product not found"));
    }

    public Product updateProduct(
            Long productId,
            Product updatedProduct) {

        Product existingProduct =
                getProductById(productId);

        existingProduct.setProductName(
                updatedProduct.getProductName());

        existingProduct.setCategory(
                updatedProduct.getCategory());

        existingProduct.setBrand(
                updatedProduct.getBrand());

        existingProduct.setDescription(
                updatedProduct.getDescription());

        existingProduct.setPrice(
                updatedProduct.getPrice());

        return productRepository.save(existingProduct);
    }

    public Product updateStock(
            Long productId,
            Integer newStock) {

        Product product = getProductById(productId);

        if (newStock < 0) {

            throw new InvalidInputException(
                    "Stock cannot be negative");
        }

        product.setStockAmount(newStock);

        if (newStock > 0) {

            product.setIsAvailable(true);

        } else {

            product.setIsAvailable(false);

        }

        return productRepository.save(product);
    }

    public Product disableProduct(Long productId) {

        Product product = getProductById(productId);

        product.setIsAvailable(false);

        return productRepository.save(product);
    }

    public void deleteProduct(Long productId) {

        Product product = getProductById(productId);

        productRepository.delete(product);
    }



}