/**
 * Week3_WaterBill.java
 * 
 * This program calculates a water bill based on the number of units consumed.
 * 
 * Pricing Structure (if-else):
 * - 0-30 units:    20 KES per unit
 * - 31-60 units:  25 KES per unit
 * - Above 60:     30 KES per unit
 * 

 */
import java.util.Scanner;  // Import Scanner class for user input

public class Week3_WaterBill {
    
    // Constants for pricing tiers
    private static final double RATE_TIER1 = 20.0;   // 0-30 units
    private static final double RATE_TIER2 = 25.0;   // 31-60 units
    private static final double RATE_TIER3 = 30.0;   // above 60 units
    
    private static final int TIER1_MAX = 30;
    private static final int TIER2_MAX = 60;
    
    /**
     * Main method - Entry point of the program
     * @param args Command line arguments (not used)
     */
    public static void main(String[] args) {
        
        // Create Scanner object to read user input
        Scanner scanner = new Scanner(System.in);
        
        // Declare variable for units consumed
        int units;
        
        // Prompt user for units consumed
        System.out.print("Enter the number of water units consumed: ");
        units = scanner.nextInt();
        
        // Close the scanner to prevent resource leak
        scanner.close();
        
        // Validate input
        if (units < 0) {
            System.out.println("Error: Units cannot be negative.");
            return;
        }
        
        // Calculate bill based on units using if-else statements
        double totalBill;
        double ratePerUnit;
        String tierDescription;
        
        if (units <= TIER1_MAX) {
            // Tier 1: 0-30 units @ 20 KES
            ratePerUnit = RATE_TIER1;
            tierDescription = "Tier 1 (0-30 units @ 20 KES)";
            totalBill = units * RATE_TIER1;
        } else if (units <= TIER2_MAX) {
            // Tier 2: 31-60 units @ 25 KES
            ratePerUnit = RATE_TIER2;
            tierDescription = "Tier 2 (31-60 units @ 25 KES)";
            totalBill = units * RATE_TIER2;
        } else {
            // Tier 3: Above 60 units @ 30 KES
            ratePerUnit = RATE_TIER3;
            tierDescription = "Tier 3 (Above 60 units @ 30 KES)";
            totalBill = units * RATE_TIER3;
        }
        
        // Display the results formatted to 2 decimal places
        System.out.println();
        System.out.println("===================================");
        System.out.println("        WATER BILL CALCULATOR");
        System.out.println("===================================");
        System.out.println("Units Consumed: " + units);
        System.out.println("Pricing Tier:  " + tierDescription);
        System.out.println("Rate per Unit: KES " + ratePerUnit);
        System.out.println("----------------------------------------");
        System.out.printf("Total Bill:    KES %.2f%n", totalBill);
        System.out.println("===================================");
    }
}
