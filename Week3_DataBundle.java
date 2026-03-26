/**
 * Week3_DataBundle.java
 * 
 * This program displays data bundle options and their prices using a switch statement.
 * 
 * Menu Options:
 * - 1: 100MB @ 50 KES
 * - 2: 500MB @ 200 KES
 * - 3: 1GB @ 350 KES
 * - 4: 2GB @ 600 KES
 * 

 */
import java.util.Scanner;  // Import Scanner class for user input

public class Week3_DataBundle {
    
    /**
     * Main method - Entry point of the program
     * @param args Command line arguments (not used)
     */
    public static void main(String[] args) {
        
        // Create Scanner object to read user input
        Scanner scanner = new Scanner(System.in);
        
        // Display menu options
        System.out.println("===================================");
        System.out.println("     DATA BUNDLE PURCHASE MENU");
        System.out.println("===================================");
        System.out.println("1. 100MB  - 50 KES");
        System.out.println("2. 500MB  - 200 KES");
        System.out.println("3. 1GB    - 350 KES");
        System.out.println("4. 2GB    - 600 KES");
        System.out.println("===================================");
        
        // Prompt user for their choice
        System.out.print("Enter your choice (1-4): ");
        int choice = scanner.nextInt();
        
        // Close the scanner to prevent resource leak
        scanner.close();
        
        // Process user's choice using switch statement
        switch (choice) {
            case 1:
                System.out.println();
                System.out.println("You selected: 1. 100MB @ 50 KES");
                System.out.println("Data Bundle: 100MB");
                System.out.println("Price: KES 50");
                break;
                
            case 2:
                System.out.println();
                System.out.println("You selected: 2. 500MB @ 200 KES");
                System.out.println("Data Bundle: 500MB");
                System.out.println("Price: KES 200");
                break;
                
            case 3:
                System.out.println();
                System.out.println("You selected: 3. 1GB @ 350 KES");
                System.out.println("Data Bundle: 1GB");
                System.out.println("Price: KES 350");
                break;
                
            case 4:
                System.out.println();
                System.out.println("You selected: 4. 2GB @ 600 KES");
                System.out.println("Data Bundle: 2GB");
                System.out.println("Price: KES 600");
                break;
                
            default:
                // Handle invalid choices
                System.out.println();
                System.out.println("Invalid choice. Please select 1-4.");
                break;
        }
        
        System.out.println("===================================");
    }
}
