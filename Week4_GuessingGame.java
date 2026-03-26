/**
 * Week4_GuessingGame.java
 * 
 * This program implements a number guessing game using a while loop.
 * The user has to guess a random number between 1 and 20.
 * The program provides feedback: "Too high!", "Too low!", or "Congratulations!"
 * 

 */
import java.util.Scanner;  // Import Scanner class for user input
import java.util.Random;   // Import Random class for generating random numbers

public class Week4_GuessingGame {
    
    /**
     * Main method - Entry point of the program
     * @param args Command line arguments (not used)
     */
    public static void main(String[] args) {
        
        // Create Scanner object to read user input
        Scanner scanner = new Scanner(System.in);
        
        // Create Random object to generate random numbers
        Random random = new Random();
        
        // Generate a random number between 1 and 20 (inclusive)
        // nextInt(20) generates 0-19, so add 1 to get 1-20
        int targetNumber = random.nextInt(20) + 1;
        
        // Display welcome message and game instructions
        System.out.println("===================================");
        System.out.println("      NUMBER GUESSING GAME");
        System.out.println("===================================");
        System.out.println("I'm thinking of a number between 1 and 20.");
        System.out.println("Can you guess it?");
        System.out.println("===================================");
        
        // Initialize variables
        int userGuess = 0;
        int attempts = 0;
        boolean hasGuessedCorrectly = false;
        
        // While loop: continue until user guesses correctly
        while (!hasGuessedCorrectly) {
            // Increment attempt counter
            attempts++;
            
            // Prompt user for their guess
            System.out.print("Enter your guess (#" + attempts + "): ");
            userGuess = scanner.nextInt();
            
            // Check the guess and provide feedback
            if (userGuess > targetNumber) {
                // User guessed too high
                System.out.println("Too high!");
            } else if (userGuess < targetNumber) {
                // User guessed too low
                System.out.println("Too low!");
            } else {
                // User guessed correctly
                hasGuessedCorrectly = true;
                System.out.println();
                System.out.println("Congratulations! You guessed it!");
            }
        }
        
        // Close the scanner to prevent resource leak
        scanner.close();
        
        // Display game summary
        System.out.println();
        System.out.println("===================================");
        System.out.println("         GAME SUMMARY");
        System.out.println("===================================");
        System.out.println("The number was: " + targetNumber);
        System.out.println("Total attempts: " + attempts);
        
        // Provide rating based on number of attempts
        if (attempts <= 3) {
            System.out.println("Rating: Excellent! (Under 3 guesses)");
        } else if (attempts <= 5) {
            System.out.println("Rating: Good! (Under 5 guesses)");
        } else {
            System.out.println("Rating: Keep practicing!");
        }
        
        System.out.println("===================================");
    }
}
