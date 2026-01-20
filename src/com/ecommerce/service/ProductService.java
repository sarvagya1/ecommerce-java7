package com.ecommerce.service;

import com.ecommerce.model.Product;
import com.ecommerce.repository.ProductRepository;
import com.ecommerce.util.IdGenerator;

public class ProductService {
    private ProductRepository productRepository = new ProductRepository();

    public Product addProduct(String name, double price) {
        int id = IdGenerator.generateId();
        Product product = new Product(id, name, price);
        productRepository.save(product);
        return product;
    }

    public Product getProduct(int id) {
        return productRepository.findById(id);
    }
}
