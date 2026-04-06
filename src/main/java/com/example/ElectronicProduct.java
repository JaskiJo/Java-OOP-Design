package com.example;  

public class ElectronicProduct extends Product {
    private int warrantyPeriod;

    public ElectronicProduct(int id, String name, double price, int quantity, int warrantyPeriod) {
        super(id, name, price, quantity);
        this.warrantyPeriod = warrantyPeriod;
    }

    @Override
    public String getDetails() {
        return "Electronic Product: " + getName() +
               ", Price: " + getPrice() +
               ", Quantity: " + getQuantity() +
               ", Warranty: " + warrantyPeriod + " months";
    }
}




