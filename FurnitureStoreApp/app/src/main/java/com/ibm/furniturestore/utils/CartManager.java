package com.ibm.furniturestore.utils;

import com.ibm.furniturestore.Product;
import java.util.ArrayList;
import java.util.List;

public class CartManager {

    private static CartManager instance;
    private List<Product> cartItems;

    private CartManager() {
        cartItems = new ArrayList<>();
    }

    public static synchronized CartManager getInstance() {
        if (instance == null) {
            instance = new CartManager();
        }
        return instance;
    }

    public List<Product> getCartItems() {
        return cartItems;
    }

    public void addToCart(Product product) {
        if (!isInCart(product.getId())) {
            cartItems.add(product);
        }
    }

    public void removeFromCart(int productId) {
        for (int i = 0; i < cartItems.size(); i++) {
            if (cartItems.get(i).getId() == productId) {
                cartItems.remove(i);
                break;
            }
        }
    }

    public boolean isInCart(int productId) {
        for (Product item : cartItems) {
            if (item.getId() == productId) {
                return true;
            }
        }
        return false;
    }

    public void clearCart() {
        cartItems.clear();
    }
}
