/**
 * retail_sales.java
 * 
 * This program reads sales amounts from a text file "sales.txt"
 * (one amount per line) and calculates/displays the total daily sales.
 * 

 */
import java.io.BufferedReader;  // Import BufferedReader for efficient file reading
import java.io.FileReader;     // Import FileReader for file handling
import java.io.IOException;   // Import IOException for error handling

public class retail_sales {
    
    // The name of the file containing sales data
    private static final String FILE_NAME = "sales.txt";
    
    /**
     * Main method - Entry point of the program
     * @param args Command line arguments (not used)
     */
    public static void main(String[] args) {
        
        System.out.println("===================================");
        System.out.println("       RETAIL SALES CALCULATOR");
        System.out.println("===================================");
        
        // Calculate and display total daily sales
        calculateTotalSales();
        
        System.out.println("===================================");
    }
    
    /**
     * Reads sales amounts from the file and calculates the total.
     */
    private static void calculateTotalSales() {
        
        // Try-with-resources to ensure streams are closed properly
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            
            String line;
            double totalSales = 0.0;
            int transactionCount = 0;
            
            System.out.println();
            System.out.println("Reading sales transactions...");
            System.out.println("----------------------------------------");
            
            // Read each line from the file
            while ((line = br.readLine()) != null) {
                
                // Skip empty lines
                if (line.trim().isEmpty()) {
                    continue;
                }
                
                try {
                    // Parse the sales amount from the line
                    double salesAmount = Double.parseDouble(line.trim());
                    
                    // Add to total
                    totalSales += salesAmount;
                    transactionCount++;
                    
                    // Display individual transaction
                    System.out.println("Transaction #" + transactionCount + ": KES " + salesAmount);
                    
                } catch (NumberFormatException e) {
                    // Skip invalid lines
                    System.out.println("Warning: Invalid number format: '" + line + "'");
                }
            }
            
            // Display summary
            System.out.println("----------------------------------------");
            System.out.println("Total Transactions: " + transactionCount);
            System.out.println("----------------------------------------");
            System.out.println("TOTAL DAILY SALES: KES " + totalSales);
            System.out.println("========================================");
            
            // Calculate and display average transaction
            if (transactionCount > 0) {
                double averageTransaction = totalSales / transactionCount;
                System.out.println("Average per Transaction: KES " + averageTransaction);
            }
            
        } catch (IOException e) {
            // Handle file not found or other IO errors
            System.out.println();
            System.out.println("Error: Could not read file '" + FILE_NAME + "'");
            System.out.println("Message: " + e.getMessage());
            System.out.println();
            System.out.println("Please ensure '" + FILE_NAME + "' exists in the project directory.");
            System.out.println("The file should contain one sales amount per line.");
        }
    }
}
