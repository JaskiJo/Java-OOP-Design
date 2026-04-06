package com.example;
// Inheritance : extends as it reuses the values listed in Product

public class PerishableProduct extends Product {
    private String expiryDate;

    public PerishableProduct(int id, String name, double price, int quantity, String expiryDate) {
        super(id, name, price, quantity); // calling constructor of parent class
        this.expiryDate = expiryDate; // this refres to the current object and helps
        //  to differentiate between constructor parameters with same name as 
        // written above
    }

    @Override // polymorphism: Different output for different products
    public String getDetails() {
        return "Perishable Product: " + getName() +
               ", Price: " + getPrice() +
               ", Quantity: " + getQuantity() +
               ", Expiry Date: " + expiryDate;
    }
}



