/**
 * Week3_ExamEligibility.java
 * 
 * This program determines if a student is eligible to sit for exams
 * based on attendance and average marks criteria.
 * 
 * Eligibility Criteria:
 * - Attendance >= 75% AND Average Marks >= 40
 * 

 */
import java.util.Scanner;  // Import Scanner class for user input

public class Week3_ExamEligibility {
    
    // Constants for eligibility criteria
    private static final double MINIMUM_ATTENDANCE = 75.0;
    private static final double MINIMUM_AVERAGE_MARKS = 40.0;
    
    /**
     * Main method - Entry point of the program
     * @param args Command line arguments (not used)
     */
    public static void main(String[] args) {
        
        // Create Scanner object to read user input
        Scanner scanner = new Scanner(System.in);
        
        // Declare variables
        double attendance;   // percentage
        double averageMarks; // marks out of 100
        
        // Prompt user for attendance percentage
        System.out.print("Enter your attendance percentage: ");
        attendance = scanner.nextDouble();
        
        // Prompt user for average marks
        System.out.print("Enter your average marks: ");
        averageMarks = scanner.nextDouble();
        
        // Close the scanner to prevent resource leak
        scanner.close();
        
        // Display the input values
        System.out.println();
        System.out.println("===================================");
        System.out.println("    EXAM ELIGIBILITY CHECKER");
        System.out.println("===================================");
        System.out.println("Student Records:");
        System.out.println("  Attendance:  " + attendance + "%");
        System.out.println("  Avg Marks:   " + averageMarks);
        System.out.println();
        
        // Check eligibility using AND operator
        // Both conditions must be true for eligibility
        if (attendance >= MINIMUM_ATTENDANCE && averageMarks >= MINIMUM_AVERAGE_MARKS) {
            // Student meets both criteria
            System.out.println("Eligibility Status: Eligible");
            System.out.println("You are eligible to sit for the exams!");
        } else {
            // Student does not meet one or both criteria
            System.out.println("Eligibility Status: Not eligible");
            
            // Provide specific feedback about what criteria was not met
            if (attendance < MINIMUM_ATTENDANCE) {
                System.out.println("- Attendance is below " + MINIMUM_ATTENDANCE + "%");
            }
            if (averageMarks < MINIMUM_AVERAGE_MARKS) {
                System.out.println("- Average marks are below " + MINIMUM_AVERAGE_MARKS);
            }
            System.out.println("You are NOT eligible to sit for the exams.");
        }
        
        System.out.println("===================================");
    }
}
