# Inventory Management System
Java OOP Assignment 1



## What is this?

This is a Java program that simulates a basic inventory system for a retail store. You can add products, remove them, update how many you have in stock, and check the total value of everything in your inventory.

I built two types of products — electronics (which have a warranty) and perishable goods (which have an expiry date). Both inherit from a shared base class called `Product`, which keeps things clean and avoids repeating code everywhere.



## Project Structure

Source Code— `src/main/java/com/example/`

Product.java — the foundation every product is built on
ElectronicProduct.java — for products with a warranty, like laptops and phones
PerishableProduct.java — for products with an expiry date, like milk and fish
Inventory.java — manages the full list of products
Displayable.java — an interface that enforces every product can display its details
Main.java — the entry point, run this to start the program
App.java — default Maven file, left untouched

Tests — `src/test/java/com/example/`

InventoryTest.java — 15 tests covering all the main features
AppTest.java — default Maven test

Project Root

pom.xml — Maven setup and dependencies
.gitignore — tells Git what not to upload
Readme.md — you're reading it



## How to Run It

You will need Java 17 and Maven installed. Once you have those, open a terminal inside the `InventoryProject` folder and run:

To run the program:
```bash
mvn compile exec:java -Dexec.mainClass="com.example.Main"
```

To run the tests:
```bash
mvn test
```

That is it. Everything should work straight away.



## The OOP Side of Things

This is the part the assignment is really asking about, so here is how each concept shows up in the code:

Abstraction — `Product` is abstract, meaning you cannot just create a plain `Product` object. It forces you to be specific — you have to say whether something is an `ElectronicProduct` or a `PerishableProduct`. This makes sense because in real life, every product is something specific.

Inheritance — Both `ElectronicProduct` and `PerishableProduct` extend `Product`. They get all the basic stuff (id, name, price, quantity) for free and just add whatever makes them unique on top.

Encapsulation — All the fields in `Product` are private. Nothing outside the class can just reach in and change the price or quantity directly. You have to go through the proper methods, which keeps the data safe from accidental changes.

Polymorphism — Both product types have a `getDetails()` method, but they each print different things. When you call `getDetails()` on an electronic product you get the warranty, on a perishable you get the expiry date. Same method name, different behaviour depending on the object.

Interfaces — `Displayable` is an interface with one rule — anything that implements it must have a `getDetails()` method. `Product` implements it, which means every product in the system is guaranteed to be able to display its details. It acts as a contract between the interface and the classes that follow it.



## Class Breakdown

Product — The foundation. Holds the four things every product needs: id, name, price, and quantity. It also calculates `getTotalValue()` (price times quantity) so subclasses do not have to repeat that logic. The `getDetails()` method is abstract, meaning subclasses are required to implement it themselves.

ElectronicProduct — Adds a `warrantyPeriod` field measured in months. When you display it, the warranty shows up in the output.

PerishableProduct — Adds an `expiryDate` field as a String. When you display it, the expiry date shows up in the output.

Inventory — This is the main workhorse. It holds a list of products and gives you methods to manage them: add, remove, update quantity, get the total value, and display everything. The product list is private so everything has to go through these methods.

Displayable— A simple interface that acts as a contract. Any class that implements it must provide a `getDetails()` method. `Product` implements this interface, ensuring every product in the system can display its own information.



## Tests

All 16 tests pass with 0 failures.



## Example Output

Here is what you see when you run `Main.java`:
```
All Products
Electronic Product: PS5, Price: 45000.0, Quantity: 1, Warranty: 12 months
Perishable Product: Fish, Price: 10.0, Quantity: 7, Expiry Date: 2025-04-10

Total Inventory Value: 45070.0

After Update
Electronic Product: PS5, Price: 45000.0, Quantity: 1, Warranty: 12 months
Perishable Product: Fish, Price: 10.0, Quantity: 3, Expiry Date: 2025-04-10

After Removal
Perishable Product: Fish, Price: 10.0, Quantity: 3, Expiry Date: 2025-04-10
```



## Dependencies

- Java 21
- Maven
- JUnit 4.13.2 (already set up in pom.xml, nothing extra to install)