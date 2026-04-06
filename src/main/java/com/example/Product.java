package com.example;
/* abstract is used because using product will be too general
 we need specific things */
public abstract class Product implements Displayable { // here implements displayable means product is following the rule
    // and that every product should follow and display its details
    private int id;
    private String name;
    private double price;
    private int quantity;
// private helps in protecting data plus gives controlled access
    

    public Product(int id, String name, double price, int quantity) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    //(Encapsulation): get is giving controlled access
    public int getId() { return id; }
    public String getName() { return name; }
    public double getPrice() { return price; }
    public int getQuantity() { return quantity; }

    // Update quantity
    public void updateQuantity(int quantity) {
        if (quantity >= 0) {
            this.quantity = quantity;
        }
    }

    // This avoids duplication
    public double getTotalValue() {
        return price * quantity;
    }

    // abstract declared not used sole reason is that for every product details are different
    // child class will define this
    public abstract String getDetails();
}









