/**
 * borrowed_books.java
 * 
 * This program allows a librarian to enter book titles which are
 * appended to a file called "borrowed_books.txt".
 * It displays a confirmation after each entry.
 * 

 */
import java.io.FileWriter;   // Import FileWriter for writing to files
import java.io.IOException;  // Import IOException for error handling
import java.io.PrintWriter;  // Import PrintWriter for formatted output
import java.util.Scanner;    // Import Scanner for user input

public class borrowed_books {
    
    // The name of the file to store borrowed books
    private static final String FILE_NAME = "borrowed_books.txt";
    
    /**
     * Main method - Entry point of the program
     * @param args Command line arguments (not used)
     */
    public static void main(String[] args) {
        
        // Create Scanner object to read user input
        Scanner scanner = new Scanner(System.in);
        
        // Display welcome message
        System.out.println("===================================");
        System.out.println("    BORROWED BOOKS REGISTRATION");
        System.out.println("===================================");
        
        // Ask librarian if they want to add more books
        String moreBooks = "yes";
        
        // Loop to allow multiple book entries
        while (moreBooks.equalsIgnoreCase("yes")) {
            
            // Prompt librarian for book title
            System.out.print("Enter the book title: ");
            String bookTitle = scanner.nextLine();
            
            // Append book to file
            boolean success = appendBookToFile(bookTitle);
            
            // Display confirmation
            if (success) {
                System.out.println();
                System.out.println("*** CONFIRMATION ***");
                System.out.println("Book '" + bookTitle + "' has been saved to " + FILE_NAME);
                System.out.println("*** END CONFIRMATION ***");
                System.out.println();
            } else {
                System.out.println("ERROR: Failed to save the book to file.");
                System.out.println();
            }
            
            // Ask if librarian wants to add more books
            System.out.print("Do you want to add another book? (yes/no): ");
            moreBooks = scanner.nextLine();
        }
        
        // Close the scanner
        scanner.close();
        
        System.out.println();
        System.out.println("===================================");
        System.out.println("Thank you for using the system!");
        System.out.println("===================================");
    }
    
    /**
     * Appends a book title to the borrowed_books.txt file.
     * 
     * @param bookTitle The title of the book to append
     * @return true if successful, false otherwise
     */
    private static boolean appendBookToFile(String bookTitle) {
        
        // Use try-with-resources to ensure file is closed properly
        try (FileWriter fw = new FileWriter(FILE_NAME, true);
             PrintWriter pw = new PrintWriter(fw)) {
            
            // Write the book title to the file
            pw.println(bookTitle);
            
            // Return success
            return true;
            
        } catch (IOException e) {
            // Handle any IO errors
            System.out.println("Error writing to file: " + e.getMessage());
            return false;
        }
    }
}
