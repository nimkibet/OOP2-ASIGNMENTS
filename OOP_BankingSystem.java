/**
 * OOP_BankingSystem.java
 * 
 * This program demonstrates Object-Oriented Programming with a BankAccount class.
 * Features:
 * - Private attributes: accountNumber, accountHolder, balance
 * - Public methods: deposit, withdraw, checkBalance
 * - Encapsulation with getter and setter methods
 * 

 */
import java.util.Scanner;  // Import Scanner for user input

/**
 * BankAccount class - represents a bank account
 * Demonstrates encapsulation with private attributes and public methods
 */
class BankAccount {
    
    // Private attributes (encapsulation)
    private String accountNumber;
    private String accountHolder;
    private double balance;
    
    /**
     * Constructor - Initialize a new bank account
     * @param accountNumber The account number
     * @param accountHolder The account holder's name
     * @param initialBalance The initial balance
     */
    public BankAccount(String accountNumber, String accountHolder, double initialBalance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = initialBalance;
    }
    
    // ==================== GETTER METHODS ====================
    
    /**
     * Get the account number
     * @return Account number
     */
    public String getAccountNumber() {
        return accountNumber;
    }
    
    /**
     * Get the account holder's name
     * @return Account holder name
     */
    public String getAccountHolder() {
        return accountHolder;
    }
    
    /**
     * Get the current balance
     * @return Current balance
     */
    public double getBalance() {
        return balance;
    }
    
    // ==================== SETTER METHODS ====================
    
    /**
     * Set the account number
     * @param accountNumber New account number
     */
    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }
    
    /**
     * Set the account holder's name
     * @param accountHolder New account holder name
     */
    public void setAccountHolder(String accountHolder) {
        this.accountHolder = accountHolder;
    }
    
    /**
     * Set the balance (for deposits/withdrawals)
     * @param balance New balance
     */
    private void setBalance(double balance) {
        this.balance = balance;
    }
    
    // ==================== OPERATIONAL METHODS ====================
    
    /**
     * Deposit money into the account
     * @param amount Amount to deposit
     * @return true if successful, false otherwise
     */
    public boolean deposit(double amount) {
        if (amount > 0) {
            balance = balance + amount;
            System.out.println("Deposit successful! Amount: KES " + amount);
            return true;
        } else {
            System.out.println("Invalid deposit amount!");
            return false;
        }
    }
    
    /**
     * Withdraw money from the account
     * @param amount Amount to withdraw
     * @return true if successful, false otherwise
     */
    public boolean withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance = balance - amount;
            System.out.println("Withdrawal successful! Amount: KES " + amount);
            return true;
        } else if (amount > balance) {
            System.out.println("Insufficient funds! Available balance: KES " + balance);
            return false;
        } else {
            System.out.println("Invalid withdrawal amount!");
            return false;
        }
    }
    
    /**
     * Check and display the current balance
     */
    public void checkBalance() {
        System.out.println("===================================");
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Current Balance: KES " + balance);
        System.out.println("===================================");
    }
}

/**
 * Main class - Demonstrates the BankAccount class
 */
public class OOP_BankingSystem {
    
    /**
     * Main method - Entry point of the program
     */
    public static void main(String[] args) {
        
        // Create a bank account using the constructor
        BankAccount account = new BankAccount("ACC001", "John Doe", 10000.0);
        
        // Display initial account info
        System.out.println("===================================");
        System.out.println("    BANKING SYSTEM DEMO");
        System.out.println("===================================");
        account.checkBalance();
        
        // Create scanner for user input
        Scanner scanner = new Scanner(System.in);
        
        // Menu-driven interface
        int choice;
        do {
            // Display menu
            System.out.println("\n----- BANK MENU -----");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            
            choice = scanner.nextInt();
            
            switch (choice) {
                case 1:
                    System.out.print("Enter amount to deposit: ");
                    double depositAmount = scanner.nextDouble();
                    account.deposit(depositAmount);
                    account.checkBalance();
                    break;
                    
                case 2:
                    System.out.print("Enter amount to withdraw: ");
                    double withdrawAmount = scanner.nextDouble();
                    account.withdraw(withdrawAmount);
                    account.checkBalance();
                    break;
                    
                case 3:
                    account.checkBalance();
                    break;
                    
                case 4:
                    System.out.println("Thank you for using our banking system!");
                    break;
                    
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
            
        } while (choice != 4);
        
        // Close scanner
        scanner.close();
    }
}
