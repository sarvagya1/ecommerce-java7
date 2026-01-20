package com.ecommerce.service;

import com.ecommerce.model.CartItem;
import com.ecommerce.model.Product;
import java.util.ArrayList;
import java.util.List;

public class CartService {
    private List<CartItem> cart = new ArrayList<CartItem>();

    public void addToCart(Product product, int quantity) {
        cart.add(new CartItem(product, quantity));
    }

    public List<CartItem> getCartItems() {
        return cart;
    }

    public double calculateTotal() {
        double total = 0;
        for (CartItem item : cart) {
            total += item.getTotalPrice();
        }
        return total;
    }
}
