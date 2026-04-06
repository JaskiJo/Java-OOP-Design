package com.example;
import static org.junit.Assert.*;
import org.junit.Test;

public class InventoryTest {

    //  Test 1 
    @Test
    public void testAddProduct() {
        System.out.println("\n[ Test 1 ] Adding a single product to inventory");
        Inventory inv = new Inventory();
        Product p = new ElectronicProduct(1, "Laptop", 1000, 2, 12);
        inv.addProduct(p);
        System.out.println("   Added a Laptop to an empty inventory.");
        System.out.println("   Expected count: 1 | Actual: " + inv.getProductCount());
        assertEquals(1, inv.getProductCount());
        System.out.println("   PASSED - Product was added successfully.\n");
    }

    //  Test 2 
    @Test
    public void testAddMultipleProducts() {
        System.out.println("\n[ Test 2 ] Adding multiple products to inventory");
        Inventory inv = new Inventory();
        inv.addProduct(new ElectronicProduct(1, "Laptop", 1000, 2, 12));
        inv.addProduct(new PerishableProduct(2, "Milk", 5, 10, "2025-03-25"));
        inv.addProduct(new ElectronicProduct(3, "Phone", 800, 3, 24));
        System.out.println("   Added 3 products: Laptop, Milk, Phone.");
        System.out.println("   Expected count: 3 | Actual: " + inv.getProductCount());
        assertEquals(3, inv.getProductCount());
        System.out.println("   PASSED - All 3 products added correctly.\n");
    }

    // Test 3 
    @Test
    public void testRemoveProduct() {
        System.out.println("\n[ Test 3 ] Removing a product by ID");
        Inventory inv = new Inventory();
        inv.addProduct(new ElectronicProduct(1, "Laptop", 1000, 2, 12));
        inv.addProduct(new PerishableProduct(2, "Milk", 5, 10, "2025-03-25"));
        inv.removeProduct(1);
        System.out.println("   Added 2 products, removed Laptop (ID 1).");
        System.out.println("   Expected count: 1 | Actual: " + inv.getProductCount());
        assertEquals(1, inv.getProductCount());
        System.out.println("   PASSED - Product removed successfully.\n");
    }

    //  Test 4 
    @Test
    public void testRemoveNonExistentProduct() {
        System.out.println("\n[ Test 4 ] Removing a product ID that does not exist");
        Inventory inv = new Inventory();
        inv.addProduct(new ElectronicProduct(1, "Laptop", 1000, 2, 12));
        inv.removeProduct(99);
        System.out.println("   Tried to remove ID 99 -- does not exist in inventory.");
        System.out.println("   Expected count: 1 | Actual: " + inv.getProductCount());
        assertEquals(1, inv.getProductCount());
        System.out.println("   PASSED - Inventory unchanged, no crash.\n");
    }

    //  Test 5 
    @Test
    public void testTotalValue() {
        System.out.println("\n[ Test 5 ] Calculating total inventory value");
        Inventory inv = new Inventory();
        inv.addProduct(new ElectronicProduct(1, "Laptop", 1000, 2, 12));
        inv.addProduct(new PerishableProduct(2, "Milk", 5, 10, "2025-03-25"));
        System.out.println("   Laptop : $1000 x 2 = $2000");
        System.out.println("   Milk   : $5    x 10 = $50");
        System.out.println("   Expected total: $2050 | Actual: $" + inv.getTotalValue());
        assertEquals(2050, inv.getTotalValue(), 0.01);
        System.out.println("   PASSED - Total value is correct.\n");
    }

    // Test 6 
    @Test
    public void testTotalValueEmptyInventory() {
        System.out.println("\n[ Test 6 ] Total value of an empty inventory");
        Inventory inv = new Inventory();
        System.out.println("   No products added.");
        System.out.println("   Expected total: $0.0 | Actual: $" + inv.getTotalValue());
        assertEquals(0.0, inv.getTotalValue(), 0.01);
        System.out.println("   PASSED - Empty inventory correctly returns $0.\n");
    }

    //  Test 7 
    @Test
    public void testUpdateQuantity() {
        System.out.println("\n[ Test 7 ] Updating a product's quantity");
        Inventory inv = new Inventory();
        Product p = new ElectronicProduct(1, "Laptop", 1000, 2, 12);
        inv.addProduct(p);
        inv.updateQuantity(1, 5);
        System.out.println("   Laptop started with quantity 2, updated to 5.");
        System.out.println("   Expected qty: 5 | Actual: " + p.getQuantity());
        assertEquals(5, p.getQuantity());
        System.out.println("   PASSED - Quantity updated correctly.\n");
    }

    // Test 8 
    @Test
    public void testUpdateQuantityToZero() {
        System.out.println("\n[ Test 8 ] Setting a product quantity to zero (out of stock)");
        Inventory inv = new Inventory();
        Product p = new ElectronicProduct(1, "Laptop", 1000, 2, 12);
        inv.addProduct(p);
        inv.updateQuantity(1, 0);
        System.out.println("   Updated Laptop quantity to 0.");
        System.out.println("   Expected qty: 0 | Actual: " + p.getQuantity());
        assertEquals(0, p.getQuantity());
        System.out.println("   PASSED - Product is now out of stock.\n");
    }

    //  Test 9 
    @Test
    public void testTotalValueAfterQuantityUpdate() {
        System.out.println("\n[ Test 9 ] Total value recalculates after quantity update");
        Inventory inv = new Inventory();
        Product p = new ElectronicProduct(1, "Laptop", 1000, 2, 12);
        inv.addProduct(p);
        inv.updateQuantity(1, 4);
        System.out.println("   Laptop: $1000 x 4 = $4000");
        System.out.println("   Expected total: $4000 | Actual: $" + inv.getTotalValue());
        assertEquals(4000, inv.getTotalValue(), 0.01);
        System.out.println("   PASSED - Total value updated after quantity change.\n");
    }

    //  Test 10 
    @Test
    public void testTotalValueAfterRemoval() {
        System.out.println("\n[ Test 10 ] Total value drops after removing a product");
        Inventory inv = new Inventory();
        inv.addProduct(new ElectronicProduct(1, "Laptop", 1000, 2, 12));
        inv.addProduct(new PerishableProduct(2, "Milk", 5, 10, "2025-03-25"));
        inv.removeProduct(2);
        System.out.println("   Removed Milk -- only Laptop ($2000) should remain.");
        System.out.println("   Expected total: $2000 | Actual: $" + inv.getTotalValue());
        assertEquals(2000, inv.getTotalValue(), 0.01);
        System.out.println("   PASSED - Total value correctly reflects removal.\n");
    }

    //  Test 11
    @Test
    public void testElectronicProductDetails() {
        System.out.println("\n[ Test 11 ] ElectronicProduct displays warranty info");
        Product p = new ElectronicProduct(1, "PS5", 500, 3, 24);
        String details = p.getDetails();
        System.out.println("   Details output: " + details);
        assertTrue(details.contains("PS5"));
        assertTrue(details.contains("24"));
        System.out.println("   PASSED - Product name and warranty period found in details.\n");
    }

    //  Test 12 
    @Test
    public void testPerishableProductDetails() {
        System.out.println("\n[ Test 12 ] PerishableProduct displays expiry date");
        Product p = new PerishableProduct(2, "Fish", 10, 7, "2025-04-10");
        String details = p.getDetails();
        System.out.println("   Details output: " + details);
        assertTrue(details.contains("Fish"));
        assertTrue(details.contains("2025-04-10"));
        System.out.println("   PASSED - Product name and expiry date found in details.\n");
    }

    // Test 13 
    @Test
    public void testProductTotalValue() {
        System.out.println("\n[ Test 13 ] Individual product total value (price x quantity)");
        Product p = new ElectronicProduct(1, "Laptop", 1000, 3, 12);
        System.out.println("   Laptop: $1000 x 3 = $3000");
        System.out.println("   Expected: $3000 | Actual: $" + p.getTotalValue());
        assertEquals(3000, p.getTotalValue(), 0.01);
        System.out.println("   PASSED - Individual product value is correct.\n");
    }

    // Test 14 
    @Test
    public void testInventoryCountAfterMultipleRemovals() {
        System.out.println("\n[ Test 14 ] Inventory count after removing multiple products");
        Inventory inv = new Inventory();
        inv.addProduct(new ElectronicProduct(1, "Laptop", 1000, 2, 12));
        inv.addProduct(new PerishableProduct(2, "Milk", 5, 10, "2025-03-25"));
        inv.addProduct(new ElectronicProduct(3, "Phone", 800, 3, 24));
        inv.removeProduct(1);
        inv.removeProduct(3);
        System.out.println("   Added 3 products, removed 2 (Laptop and Phone).");
        System.out.println("   Expected count: 1 | Actual: " + inv.getProductCount());
        assertEquals(1, inv.getProductCount());
        System.out.println("   PASSED - Count is correct after multiple removals.\n");
    }

    // Test 15 
    @Test
    public void testProductNameAndPrice() {
        System.out.println("\n[ Test 15 ] Product name and price are stored correctly");
        Product p = new PerishableProduct(1, "Bread", 3, 5, "2025-04-01");
        System.out.println("   Created Perishable product: Bread at $3.");
        System.out.println("   Expected name: Bread | Actual: " + p.getName());
        System.out.println("   Expected price: $3.0 | Actual: $" + p.getPrice());
        assertEquals("Bread", p.getName());
        assertEquals(3.0, p.getPrice(), 0.01);
        System.out.println("   PASSED - Name and price stored correctly.\n");
    }
}