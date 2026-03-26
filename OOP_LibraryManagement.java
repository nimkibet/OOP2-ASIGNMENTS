/**
 * OOP_LibraryManagement.java
 * 
 * This program demonstrates Object-Oriented Programming with library management.
 * Features:
 * - Book class: represents a book with title, author, ISBN, status
 * - Library class: manages array of max 10 books
 * - Methods: add, issue, return, and list books
 * 

 */

/**
 * Book class - represents a book in the library
 */
class Book {
    
    // Private attributes
    private String title;
    private String author;
    private String isbn;
    private boolean isAvailable;
    
    /**
     * Constructor - Initialize a new book
     */
    public Book(String title, String author, String isbn) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.isAvailable = true;  // Book is available by default
    }
    
    // Getter methods
    public String getTitle() {
        return title;
    }
    
    public String getAuthor() {
        return author;
    }
    
    public String getIsbn() {
        return isbn;
    }
    
    public boolean isAvailable() {
        return isAvailable;
    }
    
    // Setter methods
    public void setTitle(String title) {
        this.title = title;
    }
    
    public void setAuthor(String author) {
        this.author = author;
    }
    
    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }
    
    public void setAvailable(boolean available) {
        this.isAvailable = available;
    }
    
    /**
     * Issue the book
     */
    public void issueBook() {
        if (isAvailable) {
            isAvailable = false;
            System.out.println("Book '" + title + "' has been issued.");
        } else {
            System.out.println("Book '" + title + "' is not available.");
        }
    }
    
    /**
     * Return the book
     */
    public void returnBook() {
        if (!isAvailable) {
            isAvailable = true;
            System.out.println("Book '" + title + "' has been returned.");
        } else {
            System.out.println("Book '" + title + "' was not issued.");
        }
    }
    
    /**
     * Display book information
     */
    public void displayBook() {
        System.out.printf("%-30s %-20s %-15s %s%n", title, author, isbn, 
                        isAvailable ? "Available" : "Issued");
    }
}

/**
 * Library class - manages collection of books
 */
class Library {
    
    // Array to store books (max 10)
    private Book[] books;
    private int bookCount;
    private static final int MAX_BOOKS = 10;
    
    /**
     * Constructor - Initialize the library
     */
    public Library() {
        books = new Book[MAX_BOOKS];
        bookCount = 0;
    }
    
    /**
     * Add a new book to the library
     * @param title Book title
     * @param author Book author
     * @param isbn Book ISBN
     * @return true if successful, false if library is full
     */
    public boolean addBook(String title, String author, String isbn) {
        if (bookCount < MAX_BOOKS) {
            books[bookCount] = new Book(title, author, isbn);
            bookCount++;
            System.out.println("Book '" + title + "' added to the library.");
            return true;
        } else {
            System.out.println("Library is full! Cannot add more books.");
            return false;
        }
    }
    
    /**
     * Issue a book by title
     * @param title Book title to issue
     * @return true if successful, false otherwise
     */
    public boolean issueBook(String title) {
        for (int i = 0; i < bookCount; i++) {
            if (books[i].getTitle().equalsIgnoreCase(title)) {
                if (books[i].isAvailable()) {
                    books[i].issueBook();
                    return true;
                } else {
                    System.out.println("Book is already issued!");
                    return false;
                }
            }
        }
        System.out.println("Book not found!");
        return false;
    }
    
    /**
     * Return a book by title
     * @param title Book title to return
     * @return true if successful, false otherwise
     */
    public boolean returnBook(String title) {
        for (int i = 0; i < bookCount; i++) {
            if (books[i].getTitle().equalsIgnoreCase(title)) {
                if (!books[i].isAvailable()) {
                    books[i].returnBook();
                    return true;
                } else {
                    System.out.println("Book was not issued!");
                    return false;
                }
            }
        }
        System.out.println("Book not found!");
        return false;
    }
    
    /**
     * List all books in the library
     */
    public void listBooks() {
        System.out.println("\n=====================================================");
        System.out.printf("%-30s %-20s %-15s %s%n", "TITLE", "AUTHOR", "ISBN", "STATUS");
        System.out.println("=====================================================");
        
        if (bookCount == 0) {
            System.out.println("No books in the library!");
        } else {
            for (int i = 0; i < bookCount; i++) {
                books[i].displayBook();
            }
        }
        
        System.out.println("=====================================================");
        System.out.println("Total Books: " + bookCount);
    }
    
    /**
     * Get the number of books
     */
    public int getBookCount() {
        return bookCount;
    }
}

/**
 * Main class - Demonstrates the Library Management System
 */
public class OOP_LibraryManagement {
    
    public static void main(String[] args) {
        
        // Create a library
        Library library = new Library();
        
        // Add some sample books
        System.out.println("=== ADDING BOOKS ===");
        library.addBook("The Great Gatsby", "F. Scott Fitzgerald", "978-0743273565");
        library.addBook("1984", "George Orwell", "978-0451524935");
        library.addBook("To Kill a Mockingbird", "Harper Lee", "978-0061120084");
        library.addBook("Pride and Prejudice", "Jane Austen", "978-0141439518");
        library.addBook("The Catcher in the Rye", "J.D. Salinger", "978-0316769488");
        
        // List all books
        library.listBooks();
        
        // Issue a book
        System.out.println("\n=== ISSUING BOOKS ===");
        library.issueBook("1984");
        library.issueBook("Pride and Prejudice");
        library.issueBook("Nonexistent Book");
        
        // List books after issuing
        library.listBooks();
        
        // Return a book
        System.out.println("\n=== RETURNING BOOKS ===");
        library.returnBook("1984");
        library.returnBook("Nonexistent Book");
        
        // List books after returning
        library.listBooks();
    }
}
