/**
 * Week5_Methods.java
 * 
 * This program demonstrates three utility methods:
 * 1. calculateElectricBill(int units) - Calculates electricity bill based on units
 * 2. calculateFare(double km) - Calculates taxi fare based on kilometers
 * 3. convertToCelsius(double fahrenheit) - Converts Fahrenheit to Celsius
 * 

 */
import java.util.Scanner;  // Import Scanner class for user input

public class Week5_Methods {
    
    // Constants for electricity bill pricing
    private static final double RATE_FIRST_100 = 10.0;    // First 100 units @ 10 KES
    private static final double RATE_NEXT_100 = 15.0;     // Next 100 units @ 15 KES
    private static final double RATE_ABOVE_200 = 20.0;    // Above 200 units @ 20 KES
    
    // Constant for taxi fare
    private static final double FARE_PER_KM = 50.0;        // KES 50 per km
    
    /**
     * Main method - Entry point of the program
     * @param args Command line arguments (not used)
     */
    public static void main(String[] args) {
        
        // Create Scanner object to read user input
        Scanner scanner = new Scanner(System.in);
        
        // Display menu
        System.out.println("===================================");
        System.out.println("       UTILITY METHODS DEMO");
        System.out.println("===================================");
        System.out.println("1. Calculate Electric Bill");
        System.out.println("2. Calculate Taxi Fare");
        System.out.println("3. Convert Fahrenheit to Celsius");
        System.out.println("===================================");
        
        // Test Method 1: Calculate Electric Bill
        System.out.println();
        System.out.println("--- TEST: Calculate Electric Bill ---");
        System.out.print("Enter electricity units consumed: ");
        int units = scanner.nextInt();
        double bill = calculateElectricBill(units);
        System.out.println("Electric Bill: KES " + bill);
        
        // Test Method 2: Calculate Taxi Fare
        System.out.println();
        System.out.println("--- TEST: Calculate Taxi Fare ---");
        System.out.print("Enter distance in km: ");
        double km = scanner.nextDouble();
        double fare = calculateFare(km);
        System.out.println("Taxi Fare: KES " + fare);
        
        // Test Method 3: Convert Fahrenheit to Celsius
        System.out.println();
        System.out.println("--- TEST: Convert Fahrenheit to Celsius ---");
        System.out.print("Enter temperature in Fahrenheit: ");
        double fahrenheit = scanner.nextDouble();
        double celsius = convertToCelsius(fahrenheit);
        System.out.println("Temperature in Celsius: " + celsius + "°C");
        
        // Close the scanner to prevent resource leak
        scanner.close();
        
        System.out.println();
        System.out.println("===================================");
        System.out.println("All methods executed successfully!");
        System.out.println("===================================");
    }
    
    /**
     * Calculates the electricity bill based on units consumed.
     * Pricing:
     * - First 100 units @ 10 KES per unit
     * - Next 100 units (101-200) @ 15 KES per unit
     * - Above 200 units @ 20 KES per unit
     * 
     * @param units Number of electricity units consumed
     * @return Total bill amount in KES
     */
    public static double calculateElectricBill(int units) {
        double totalBill = 0.0;
        
        if (units <= 100) {
            // First 100 units @ 10 KES
            totalBill = units * RATE_FIRST_100;
        } else if (units <= 200) {
            // First 100 units @ 10 KES + remaining @ 15 KES
            totalBill = (100 * RATE_FIRST_100) + ((units - 100) * RATE_NEXT_100);
        } else {
            // First 100 @ 10 KES + next 100 @ 15 KES + above 200 @ 20 KES
            totalBill = (100 * RATE_FIRST_100) + (100 * RATE_NEXT_100) + 
                        ((units - 200) * RATE_ABOVE_200);
        }
        
        return totalBill;
    }
    
    /**
     * Calculates taxi fare based on distance in kilometers.
     * Rate: KES 50 per km
     * 
     * @param km Distance in kilometers
     * @return Total fare in KES
     */
    public static double calculateFare(double km) {
        // Calculate fare: 50 KES per km
        return km * FARE_PER_KM;
    }
    
    /**
     * Converts temperature from Fahrenheit to Celsius.
     * Formula: C = (F - 32) * 5/9
     * 
     * @param fahrenheit Temperature in Fahrenheit
     * @return Temperature in Celsius
     */
    public static double convertToCelsius(double fahrenheit) {
        // Apply the conversion formula: C = (F - 32) * 5/9
        double celsius = (fahrenheit - 32) * 5.0 / 9.0;
        return celsius;
    }
}
