package com.ecommerce.repository;

import com.ecommerce.model.Product;
import java.util.HashMap;
import java.util.Map;

public class ProductRepository {
    private Map<Integer, Product> products = new HashMap<Integer, Product>();

    public void save(Product product) {
        products.put(product.getId(), product);
    }

    public Product findById(int id) {
        return products.get(id);
    }
}
