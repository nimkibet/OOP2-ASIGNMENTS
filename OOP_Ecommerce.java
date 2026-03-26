/**
 * OOP_Ecommerce.java
 * 
 * This program demonstrates Object-Oriented Programming with e-commerce management.
 * Features:
 * - Product class: represents a product with name, price, quantity
 * - Store class: manages products
 * - Methods: sell, restock, listLowStock (< 10)
 * 

 */

/**
 * Product class - represents a product in the store
 */
class Product {
    
    // Private attributes
    private String productId;
    private String productName;
    private double price;
    private int quantity;
    
    /**
     * Constructor - Initialize a new product
     */
    public Product(String productId, String productName, double price, int quantity) {
        this.productId = productId;
        this.productName = productName;
        this.price = price;
        this.quantity = quantity;
    }
    
    // Getter methods
    public String getProductId() {
        return productId;
    }
    
    public String getProductName() {
        return productName;
    }
    
    public double getPrice() {
        return price;
    }
    
    public int getQuantity() {
        return quantity;
    }
    
    // Setter methods
    public void setProductId(String productId) {
        this.productId = productId;
    }
    
    public void setProductName(String productName) {
        this.productName = productName;
    }
    
    public void setPrice(double price) {
        this.price = price;
    }
    
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
    
    /**
     * Reduce quantity when sold
     */
    public void reduceQuantity(int amount) {
        if (amount <= quantity) {
            quantity -= amount;
        } else {
            System.out.println("Insufficient stock!");
        }
    }
    
    /**
     * Increase quantity when restocked
     */
    public void increaseQuantity(int amount) {
        if (amount > 0) {
            quantity += amount;
        }
    }
    
    /**
     * Display product information
     */
    public void displayProduct() {
        System.out.printf("ID: %-5s Name: %-20s Price: KES %-10.2f Quantity: %d%n", 
                         productId, productName, price, quantity);
    }
}

/**
 * Store class - manages collection of products
 */
class Store {
    
    // Array to store products
    private Product[] products;
    private int productCount;
    private static final int MAX_PRODUCTS = 20;
    
    /**
     * Constructor - Initialize the store
     */
    public Store() {
        products = new Product[MAX_PRODUCTS];
        productCount = 0;
    }
    
    /**
     * Add a new product
     */
    public boolean addProduct(String productId, String productName, double price, int quantity) {
        if (productCount < MAX_PRODUCTS) {
            products[productCount] = new Product(productId, productName, price, quantity);
            productCount++;
            System.out.println("Product '" + productName + "' added to store.");
            return true;
        } else {
            System.out.println("Store is full! Cannot add more products.");
            return false;
        }
    }
    
    /**
     * Find product by ID
     */
    private Product findProduct(String productId) {
        for (int i = 0; i < productCount; i++) {
            if (products[i].getProductId().equalsIgnoreCase(productId)) {
                return products[i];
            }
        }
        return null;
    }
    
    /**
     * Sell a product
     * @param productId Product ID
     * @param quantity Quantity to sell
     * @return true if successful, false otherwise
     */
    public boolean sell(String productId, int quantity) {
        Product product = findProduct(productId);
        
        if (product != null) {
            if (product.getQuantity() >= quantity) {
                product.reduceQuantity(quantity);
                double totalPrice = product.getPrice() * quantity;
                System.out.println("Sold " + quantity + " x " + product.getProductName());
                System.out.println("Total: KES " + totalPrice);
                return true;
            } else {
                System.out.println("Insufficient stock! Available: " + product.getQuantity());
                return false;
            }
        } else {
            System.out.println("Product not found!");
            return false;
        }
    }
    
    /**
     * Restock a product
     * @param productId Product ID
     * @param quantity Quantity to add
     * @return true if successful, false otherwise
     */
    public boolean restock(String productId, int quantity) {
        Product product = findProduct(productId);
        
        if (product != null) {
            if (quantity > 0) {
                product.increaseQuantity(quantity);
                System.out.println("Restocked " + quantity + " units of " + product.getProductName());
                return true;
            } else {
                System.out.println("Invalid quantity!");
                return false;
            }
        } else {
            System.out.println("Product not found!");
            return false;
        }
    }
    
    /**
     * List products with low stock (< 10)
     */
    public void listLowStock() {
        System.out.println("\n========================================");
        System.out.println("     LOW STOCK PRODUCTS (< 10 UNITS)");
        System.out.println("========================================");
        
        boolean found = false;
        for (int i = 0; i < productCount; i++) {
            if (products[i].getQuantity() < 10) {
                products[i].displayProduct();
                found = true;
            }
        }
        
        if (!found) {
            System.out.println("No products with low stock!");
        }
        
        System.out.println("========================================");
    }
    
    /**
     * List all products
     */
    public void listAllProducts() {
        System.out.println("\n========================================");
        System.out.println("         ALL PRODUCTS IN STORE");
        System.out.println("========================================");
        
        if (productCount == 0) {
            System.out.println("No products in store!");
        } else {
            for (int i = 0; i < productCount; i++) {
                products[i].displayProduct();
            }
        }
        
        System.out.println("========================================");
        System.out.println("Total Products: " + productCount);
    }
}

/**
 * Main class - Demonstrates the E-commerce System
 */
public class OOP_Ecommerce {
    
    public static void main(String[] args) {
        
        // Create a store
        Store store = new Store();
        
        // Add some products
        System.out.println("=== ADDING PRODUCTS ===");
        store.addProduct("P001", "Laptop", 50000, 5);
        store.addProduct("P002", "Mouse", 500, 25);
        store.addProduct("P003", "Keyboard", 1500, 8);
        store.addProduct("P004", "Monitor", 15000, 3);
        store.addProduct("P005", "Headphones", 3000, 15);
        store.addProduct("P006", "USB Cable", 300, 50);
        
        // List all products
        store.listAllProducts();
        
        // Sell some products
        System.out.println("\n=== SELLING PRODUCTS ===");
        store.sell("P002", 10);
        store.sell("P003", 5);
        store.sell("P001", 2);  // Should fail - only 5 available
        
        // List products after sales
        store.listAllProducts();
        
        // Restock products
        System.out.println("\n=== RESTOCKING PRODUCTS ===");
        store.restock("P001", 10);
        store.restock("P004", 5);
        
        // List products after restocking
        store.listAllProducts();
        
        // List low stock products
        store.listLowStock();
    }
}
