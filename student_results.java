/**
 * student_results.java
 * 
 * This program reads student records from a binary file "results.dat"
 * and displays them. Each record contains Name, Registration Number,
 * and Total Marks.
 * 

 */
import java.io.DataInputStream;   // Import DataInputStream for reading binary data
import java.io.FileInputStream;   // Import FileInputStream for file handling
import java.io.IOException;       // Import IOException for error handling

public class student_results {
    
    // The name of the binary file containing student results
    private static final String FILE_NAME = "results.dat";
    
    /**
     * Main method - Entry point of the program
     * @param args Command line arguments (not used)
     */
    public static void main(String[] args) {
        
        System.out.println("===================================");
        System.out.println("      STUDENT RESULTS READER");
        System.out.println("===================================");
        
        // Attempt to read and display student records
        boolean hasRecords = readStudentRecords();
        
        if (!hasRecords) {
            System.out.println("No student records found or file not found.");
            System.out.println("Please ensure '" + FILE_NAME + "' exists in the project directory.");
        }
        
        System.out.println("===================================");
    }
    
    /**
     * Reads student records from the binary file and displays them.
     * 
     * @return true if records were found and displayed, false otherwise
     */
    private static boolean readStudentRecords() {
        
        // Try-with-resources to ensure streams are closed properly
        try (FileInputStream fis = new FileInputStream(FILE_NAME);
             DataInputStream dis = new DataInputStream(fis)) {
            
            boolean hasRecords = false;
            int studentCount = 0;
            
            // Display table header
            System.out.println();
            System.out.println("-----------------------------------------------------");
            System.out.printf("%-5s %-20s %-15s %s%n", "No.", "Name", "Reg No.", "Total Marks");
            System.out.println("-----------------------------------------------------");
            
            // Read records until end of file
            // Each record: String name, String regNo, double totalMarks
            while (dis.available() > 0) {
                
                try {
                    // Read student data from binary file
                    String name = dis.readUTF();
                    String regNo = dis.readUTF();
                    double totalMarks = dis.readDouble();
                    
                    // Display the record
                    studentCount++;
                    System.out.printf("%-5d %-20s %-15s %.2f%n", 
                                     studentCount, name, regNo, totalMarks);
                    
                    hasRecords = true;
                    
                } catch (IOException e) {
                    // Break if there's an error reading a record
                    break;
                }
            }
            
            // Display footer
            System.out.println("-----------------------------------------------------");
            System.out.println("Total Students: " + studentCount);
            
            return hasRecords;
            
        } catch (IOException e) {
            // Handle file not found or other IO errors
            System.out.println("Error reading file: " + e.getMessage());
            return false;
        }
    }
}
