/**
 * Week4_Password.java
 * 
 * This program implements a password validation system using a do-while loop.
 * The user is prompted to enter a password until they enter the correct one ("1234").
 * Once correct, "Access Granted" is displayed.
 * 

 */
import java.util.Scanner;  // Import Scanner class for user input

public class Week4_Password {
    
    // The correct password
    private static final String CORRECT_PASSWORD = "1234";
    
    /**
     * Main method - Entry point of the program
     * @param args Command line arguments (not used)
     */
    public static void main(String[] args) {
        
        // Create Scanner object to read user input
        Scanner scanner = new Scanner(System.in);
        
        // Variable to store user's password attempt
        String enteredPassword;
        
        // Display welcome message
        System.out.println("===================================");
        System.out.println("       PASSWORD VERIFICATION");
        System.out.println("===================================");
        System.out.println("Please enter your password.");
        System.out.println("Hint: The password is 1234");
        System.out.println("===================================");
        
        // Do-while loop: executes at least once, then checks condition
        // This ensures the user is prompted at least once
        do {
            // Prompt user for password
            System.out.print("Enter password: ");
            enteredPassword = scanner.nextLine();
            
            // Check if password is correct
            if (!enteredPassword.equals(CORRECT_PASSWORD)) {
                // Password is incorrect - notify user and loop continues
                System.out.println("Incorrect password. Try again.");
                System.out.println();
            }
            
        } while (!enteredPassword.equals(CORRECT_PASSWORD));
        
        // Close the scanner to prevent resource leak
        scanner.close();
        
        // Display success message after correct password
        System.out.println();
        System.out.println("===================================");
        System.out.println("       ACCESS GRANTED");
        System.out.println("===================================");
        System.out.println("Welcome! You have successfully logged in.");
        System.out.println("===================================");
    }
}
