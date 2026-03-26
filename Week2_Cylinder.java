/**
 * Week2_Cylinder.java
 * 
 * This program calculates the volume and surface area of a cylinder
 * based on user inputs for radius and height.
 * 
 * Formulas:
 * - Volume = π * r² * h
 * - Surface Area = 2πr² + 2πrh
 * 

 */
import java.util.Scanner;  // Import Scanner class for user input

public class Week2_Cylinder {
    
    /**
     * Main method - Entry point of the program
     * @param args Command line arguments (not used)
     */
    public static void main(String[] args) {
        
        // Create Scanner object to read user input
        Scanner scanner = new Scanner(System.in);
        
        // Declare variables for radius and height
        double radius;
        double height;
        
        // Prompt user for radius
        System.out.print("Enter the radius of the cylinder (in units): ");
        radius = scanner.nextDouble();
        
        // Prompt user for height
        System.out.print("Enter the height of the cylinder (in units): ");
        height = scanner.nextDouble();
        
        // Close the scanner to prevent resource leak
        scanner.close();
        
        // Calculate Volume: V = π * r² * h
        double volume = Math.PI * Math.pow(radius, 2) * height;
        
        // Calculate Surface Area: SA = 2πr² + 2πrh
        // This can be simplified to: SA = 2πr(r + h)
        double surfaceArea = 2 * Math.PI * radius * (radius + height);
        
        // Display the results formatted to 2 decimal places
        System.out.println();
        System.out.println("===================================");
        System.out.println("      CYLINDER CALCULATIONS");
        System.out.println("===================================");
        System.out.println("Input Values:");
        System.out.println("  Radius: " + radius + " units");
        System.out.println("  Height: " + height + " units");
        System.out.println();
        System.out.printf("Volume:          %.2f cubic units%n", volume);
        System.out.printf("Surface Area:    %.2f square units%n", surfaceArea);
        System.out.println("===================================");
    }
}
