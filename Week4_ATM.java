/**
 * Week4_ATM.java
 * 
 * This program simulates an ATM withdrawal system using a while loop.
 * It continues to process withdrawals until the balance is zero or negative.
 * 

 */
import java.util.Scanner;  // Import Scanner class for user input

public class Week4_ATM {
    
    /**
     * Main method - Entry point of the program
     * @param args Command line arguments (not used)
     */
    public static void main(String[] args) {
        
        // Create Scanner object to read user input
        Scanner scanner = new Scanner(System.in);
        
        // Initialize account balance
        double balance;
        
        // Prompt user for initial balance
        System.out.print("Enter your initial account balance (KES): ");
        balance = scanner.nextDouble();
        
        // Close the scanner - we'll use a fixed withdrawal amount for simulation
        scanner.close();
        
        // Display header
        System.out.println();
        System.out.println("===================================");
        System.out.println("         ATM SIMULATION");
        System.out.println("===================================");
        System.out.println("Initial Balance: KES " + balance);
        System.out.println("Withdrawal Amount: KES 500 per transaction");
        System.out.println("===================================");
        System.out.println();
        
        // Fixed withdrawal amount per transaction
        double withdrawalAmount = 500.0;
        int transactionCount = 0;
        
        // While loop: continue as long as balance is positive
        // Once balance is zero or negative, the loop exits
        while (balance > 0) {
            transactionCount++;
            
            // Check if we can withdraw the full amount
            if (balance >= withdrawalAmount) {
                balance = balance - withdrawalAmount;
                System.out.println("Transaction #" + transactionCount + ": Withdrew KES " + withdrawalAmount + " | Remaining Balance: KES " + balance);
            } else {
                // If balance is less than withdrawal amount, withdraw remaining balance
                System.out.println("Transaction #" + transactionCount + ": Withdrew KES " + balance + " | Remaining Balance: KES 0.00");
                balance = 0;
            }
        }
        
        // Display final summary
        System.out.println();
        System.out.println("===================================");
        System.out.println("       TRANSACTION SUMMARY");
        System.out.println("===================================");
        System.out.println("Total Transactions: " + transactionCount);
        System.out.println("Final Balance: KES 0.00");
        System.out.println("Account Status: EMPTY");
        System.out.println("===================================");
    }
}
