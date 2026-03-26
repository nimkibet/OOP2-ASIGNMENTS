/**
 * Week2_BankLoan.java
 * 
 * This program determines if a user qualifies for a bank loan
 * based on age and income criteria.
 * 
 * Eligibility Criteria:
 * - Age must be >= 21 AND Income must be >= 21000 KES
 * 

 */
import java.util.Scanner;  // Import Scanner class for user input

public class Week2_BankLoan {
    
    // Constants for loan eligibility criteria
    private static final int MINIMUM_AGE = 21;
    private static final double MINIMUM_INCOME = 21000.0;
    
    /**
     * Main method - Entry point of the program
     * @param args Command line arguments (not used)
     */
    public static void main(String[] args) {
        
        // Create Scanner object to read user input
        Scanner scanner = new Scanner(System.in);
        
        // Declare variables for age and income
        int age;
        double income;
        
        // Prompt user for age
        System.out.print("Enter your age: ");
        age = scanner.nextInt();
        
        // Prompt user for income in KES
        System.out.print("Enter your monthly income (KES): ");
        income = scanner.nextDouble();
        
        // Close the scanner to prevent resource leak
        scanner.close();
        
        // Display the input values
        System.out.println();
        System.out.println("===================================");
        System.out.println("      LOAN ELIGIBILITY CHECK");
        System.out.println("===================================");
        System.out.println("Your Details:");
        System.out.println("  Age: " + age + " years");
        System.out.println("  Income: KES " + income);
        System.out.println();
        
        // Check loan eligibility using AND operator
        // Both conditions must be true for approval
        if (age >= MINIMUM_AGE && income >= MINIMUM_INCOME) {
            // User meets both criteria
            System.out.println("Result: Congratulations you qualify for a loan.");
        } else {
            // User does not meet one or both criteria
            System.out.println("Result: Unfortunately, we are unable to offer you a loan at this time.");
        }
        
        System.out.println("===================================");
        
        // Display eligibility requirements for reference
        System.out.println("Requirements: Age >= " + MINIMUM_AGE + " AND Income >= KES " + MINIMUM_INCOME);
    }
}
