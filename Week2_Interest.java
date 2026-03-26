/**
 * Week2_Interest.java
 * 
 * This program calculates Simple Interest and Compound Interest
 * based on user inputs for principal, time, and rate.
 * 
 * Formulas:
 * - Simple Interest = (Principal * Time * Rate) / 100
 * - Compound Interest = Principal * (1 + Rate/100)^Time - Principal
 * 

 */
import java.util.Scanner;  // Import Scanner class for user input

public class Week2_Interest {
    
    /**
     * Main method - Entry point of the program
     * @param args Command line arguments (not used)
     */
    public static void main(String[] args) {
        
        // Create Scanner object to read user input
        Scanner scanner = new Scanner(System.in);
        
        // Declare variables for principal, time, and rate
        double principal;
        double time;       // in years
        double rate;       // per annum
        
        // Prompt user for principal amount
        System.out.print("Enter the Principal amount (KES): ");
        principal = scanner.nextDouble();
        
        // Prompt user for time period
        System.out.print("Enter the Time period (in years): ");
        time = scanner.nextDouble();
        
        // Prompt user for interest rate
        System.out.print("Enter the Rate of interest (% per annum): ");
        rate = scanner.nextDouble();
        
        // Close the scanner to prevent resource leak
        scanner.close();
        
        // Calculate Simple Interest
        // Formula: SI = (P * T * R) / 100
        double simpleInterest = (principal * time * rate) / 100;
        
        // Calculate Compound Interest
        // Formula: CI = P * (1 + R/100)^T - P
        double compoundInterest = principal * Math.pow((1 + rate / 100), time) - principal;
        
        // Calculate total amounts
        double totalSimpleAmount = principal + simpleInterest;
        double totalCompoundAmount = principal + compoundInterest;
        
        // Display the results formatted to 2 decimal places
        System.out.println();
        System.out.println("===================================");
        System.out.println("       INTEREST CALCULATOR");
        System.out.println("===================================");
        System.out.println("Input Values:");
        System.out.println("  Principal:  KES " + principal);
        System.out.println("  Time:       " + time + " years");
        System.out.println("  Rate:       " + rate + "% per annum");
        System.out.println();
        System.out.println("Results:");
        System.out.println("----------------------------------------");
        System.out.printf("Simple Interest:        KES %.2f%n", simpleInterest);
        System.out.printf("Total (Simple):          KES %.2f%n", totalSimpleAmount);
        System.out.println("----------------------------------------");
        System.out.printf("Compound Interest:      KES %.2f%n", compoundInterest);
        System.out.printf("Total (Compound):       KES %.2f%n", totalCompoundAmount);
        System.out.println("===================================");
        
        // Show difference between compound and simple interest
        double interestDiff = compoundInterest - simpleInterest;
        System.out.printf("Interest Difference:     KES %.2f%n", interestDiff);
        System.out.println("(Compound - Simple)");
    }
}
