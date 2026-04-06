package com.example;
public class Main {
    public static void main(String[] args) {
        // This helps in execution of our programme as every java code to run you need a main method
        Inventory inventory = new Inventory(); // initiated inventory class

        Product p1 = new ElectronicProduct(1, "Laptop", 1200, 5, 24);
        Product p2 = new PerishableProduct(2, "Fish", 10, 7, "2025-04-10");
        Product p3 = new ElectronicProduct(3, "PS5", 45000, 3, 12);
        Product p4 = new PerishableProduct(4, "Milk", 5, 20, "2025-04-05");
        Product p5 = new ElectronicProduct(5, "Headphones", 250, 10, 6);
        // Polymorphism parent type can store child object

        inventory.addProduct(p1);
        inventory.addProduct(p2);
        inventory.addProduct(p3);
        inventory.addProduct(p4);
        inventory.addProduct(p5);
        // Encapsulation product list managed through methods, not directly

        System.out.println(" All Products ");
        inventory.displayProducts();
        // Calls child specific class for details

        double totalValue = inventory.getTotalValue();
        System.out.println("\nTotal Inventory Value: " + totalValue);

        inventory.updateQuantity(2, 3);
        // Encapsulation updates quantity safely

        System.out.println("\n After Update ");
        inventory.displayProducts();

        inventory.removeProduct(1);

        System.out.println("\n After Removal ");
        inventory.displayProducts();
    }
}
