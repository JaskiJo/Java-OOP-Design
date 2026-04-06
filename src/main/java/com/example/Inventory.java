package com.example;
import java.util.ArrayList;
import java.util.List;

public class Inventory {
    private List<Product> products;
    // Here <Product> stores electronic and perishable products

    public Inventory() {
        products = new ArrayList<>();
    }

    // Add product
    public void addProduct(Product product) {
        products.add(product);
    }

    // Remove product by ID
    public void removeProduct(int id) {
        products.removeIf(p -> p.getId() == id);
    }

    // Update quantity
    public void updateQuantity(int id, int quantity) {
        for (Product p : products) {
            if (p.getId() == id) {
                p.updateQuantity(quantity);
                break; // stop the loop once found
            }
        }
    }

    // Calculate total value
    public double getTotalValue() {
        double total = 0;
        for (Product p : products) {
            total += p.getTotalValue();
        }
        return total;
    }

    // Display products
    public void displayProducts() {
        for (Product p : products) {
            System.out.println(p.getDetails());
        }
    }

    // Used for testing
    public int getProductCount() {
        return products.size();
    }
}
