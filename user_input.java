/**
 * user_input.java
 * 
 * This program prompts the user for personal information including
 * Height, Bank Balance, and Phone Number, then displays them back formatted.
 * 

 */
import java.util.Scanner;  // Import Scanner class for user input

public class user_input {
    
    /**
     * Main method - Entry point of the program
     * @param args Command line arguments (not used)
     */
    public static void main(String[] args) {
        
        // Create Scanner object to read user input
        Scanner scanner = new Scanner(System.in);
        
        // Prompt and read Height (float)
        System.out.print("Enter your Height (in meters): ");
        float height = scanner.nextFloat();
        
        // Clear the newline character left by nextFloat()
        scanner.nextLine();
        
        // Prompt and read Bank Balance in KES (double)
        System.out.print("Enter your Bank Balance (KES): ");
        double bankBalance = scanner.nextDouble();
        
        // Clear the newline character left by nextDouble()
        scanner.nextLine();
        
        // Prompt and read Phone Number (String)
        System.out.print("Enter your Phone Number: ");
        String phoneNumber = scanner.nextLine();
        
        // Close the scanner to prevent resource leak
        scanner.close();
        
        // Display the information back in a formatted manner
        System.out.println();
        System.out.println("===================================");
        System.out.println("       USER INFORMATION");
        System.out.println("===================================");
        System.out.printf("Height:        %.2f meters%n", height);
        System.out.printf("Bank Balance:  KES %.2f%n", bankBalance);
        System.out.println("Phone Number:  " + phoneNumber);
        System.out.println("===================================");
    }
}
