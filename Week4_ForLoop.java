/**
 * Week4_ForLoop.java
 * 
 * This program uses a for loop to print numbers from 100 down to 50
 * on separate lines.
 * 

 */
public class Week4_ForLoop {
    
    /**
     * Main method - Entry point of the program
     * @param args Command line arguments (not used)
     */
    public static void main(String[] args) {
        
        // Display header
        System.out.println("===================================");
        System.out.println("    COUNTING DOWN FROM 100 TO 50");
        System.out.println("===================================");
        System.out.println();
        
        // For loop: starts at 100, decrements by 1, stops at 50
        // Syntax: for(initialization; condition; increment/decrement)
        for (int number = 100; number >= 50; number--) {
            // Print each number on a new line
            System.out.println(number);
        }
        
        System.out.println();
        System.out.println("===================================");
        System.out.println("Countdown complete!");
        System.out.println("Total numbers printed: " + (100 - 50 + 1));
        System.out.println("===================================");
    }
}
