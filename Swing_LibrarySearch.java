/**
 * Swing_LibrarySearch.java
 * 
 * A Swing-based library search application with:
 * - Search field for case-insensitive search
 * - JTable displaying books (Title, Author, ISBN, Availability)
 * - JList for search history
 * - JMenuBar with menu options
 * - 10 sample books pre-populated
 * 

 */
import javax.swing.*;           // Import Swing components
import javax.swing.table.*;      // Import table components
import java.awt.*;              // Import AWT components
import java.awt.event.*;        // Import event handling
import java.util.ArrayList;      // Import ArrayList
import java.util.List;           // Import List

public class Swing_LibrarySearch extends JFrame implements ActionListener {
    
    // Components
    private JTextField txtSearch;
    private JButton btnSearch, btnClear;
    private JTable table;
    private DefaultTableModel tableModel;
    private JList<String> historyList;
    private DefaultListModel<String> historyModel;
    
    // Sample book data
    private Object[][] bookData = {
        {"The Great Gatsby", "F. Scott Fitzgerald", "978-0743273565", "Available"},
        {"1984", "George Orwell", "978-0451524935", "Available"},
        {"To Kill a Mockingbird", "Harper Lee", "978-0061120084", "Borrowed"},
        {"Pride and Prejudice", "Jane Austen", "978-0141439518", "Available"},
        {"The Catcher in the Rye", "J.D. Salinger", "978-0316769488", "Available"},
        {"Animal Farm", "George Orwell", "978-0451526342", "Borrowed"},
        {"Lord of the Flies", "William Golding", "978-0399501487", "Available"},
        {"Brave New World", "Aldous Huxley", "978-0060850524", "Available"},
        {"The Hobbit", "J.R.R. Tolkien", "978-0547928227", "Borrowed"},
        {"Fahrenheit 451", "Ray Bradbury", "978-1451673319", "Available"}
    };
    
    // Column names
    private String[] columnNames = {"Title", "Author", "ISBN", "Availability"};
    
    // List to keep original data for filtering
    private List<Object[]> originalData;
    
    /**
     * Constructor - Sets up the GUI
     */
    public Swing_LibrarySearch() {
        // Set frame properties
        setTitle("Library Book Search");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        // Initialize data list
        originalData = new ArrayList<>();
        for (Object[] row : bookData) {
            originalData.add(row);
        }
        
        // Create menu bar
        setJMenuBar(createMenuBar());
        
        // Create main panel
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Create search panel
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        searchPanel.add(new JLabel("Search:"));
        txtSearch = new JTextField(30);
        txtSearch.addActionListener(this);  // Allow Enter key to search
        searchPanel.add(txtSearch);
        
        btnSearch = new JButton("Search");
        btnSearch.addActionListener(this);
        searchPanel.add(btnSearch);
        
        btnClear = new JButton("Clear");
        btnClear.addActionListener(this);
        searchPanel.add(btnClear);
        
        mainPanel.add(searchPanel, BorderLayout.NORTH);
        
        // Create table
        tableModel = new DefaultTableModel(bookData, columnNames);
        table = new JTable(tableModel) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;  // Make cells non-editable
            }
        };
        
        // Set column widths
        table.getColumnModel().getColumn(0).setPreferredWidth(250);
        table.getColumnModel().getColumn(1).setPreferredWidth(150);
        table.getColumnModel().getColumn(2).setPreferredWidth(130);
        table.getColumnModel().getColumn(3).setPreferredWidth(100);
        
        // Add table to scroll pane
        JScrollPane tableScrollPane = new JScrollPane(table);
        tableScrollPane.setPreferredSize(new Dimension(600, 400));
        mainPanel.add(tableScrollPane, BorderLayout.CENTER);
        
        // Create history panel
        JPanel historyPanel = new JPanel(new BorderLayout());
        historyPanel.setBorder(BorderFactory.createTitledBorder("Search History"));
        historyModel = new DefaultListModel<>();
        historyList = new JList<>(historyModel);
        JScrollPane historyScrollPane = new JScrollPane(historyList);
        historyScrollPane.setPreferredSize(new Dimension(200, 400));
        historyPanel.add(historyScrollPane, BorderLayout.CENTER);
        
        mainPanel.add(historyPanel, BorderLayout.EAST);
        
        // Add main panel to frame
        add(mainPanel);
    }
    
    /**
     * Create menu bar
     */
    private JMenuBar createMenuBar() {
        JMenuBar menuBar = new JMenuBar();
        
        // File menu
        JMenu fileMenu = new JMenu("File");
        JMenuItem exitItem = new JMenuItem("Exit");
        exitItem.addActionListener(e -> System.exit(0));
        fileMenu.add(exitItem);
        
        // Help menu
        JMenu helpMenu = new JMenu("Help");
        JMenuItem aboutItem = new JMenuItem("About");
        aboutItem.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, 
                "Library Book Search v1.0\nSearch and manage library books",
                "About", JOptionPane.INFORMATION_MESSAGE);
        });
        helpMenu.add(aboutItem);
        
        menuBar.add(fileMenu);
        menuBar.add(helpMenu);
        
        return menuBar;
    }
    
    /**
     * Handle button click events
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        
        if (e.getSource() == btnSearch || e.getSource() == txtSearch) {
            // Perform search
            String searchTerm = txtSearch.getText().trim();
            
            if (!searchTerm.isEmpty()) {
                // Add to search history
                if (!historyModel.contains(searchTerm)) {
                    historyModel.addElement(searchTerm);
                }
                
                // Perform case-insensitive search
                filterTable(searchTerm);
            } else {
                // Show all books if search is empty
                showAllBooks();
            }
            
        } else if (e.getSource() == btnClear) {
            // Clear search and show all books
            txtSearch.setText("");
            showAllBooks();
        }
    }
    
    /**
     * Filter table based on search term (case-insensitive)
     */
    private void filterTable(String searchTerm) {
        // Clear existing data
        tableModel.setRowCount(0);
        
        // Search in all columns (case-insensitive)
        String lowerSearchTerm = searchTerm.toLowerCase();
        
        for (Object[] row : originalData) {
            boolean match = false;
            
            // Check each column
            for (Object cell : row) {
                if (cell.toString().toLowerCase().contains(lowerSearchTerm)) {
                    match = true;
                    break;
                }
            }
            
            // Add row if it matches
            if (match) {
                tableModel.addRow(row);
            }
        }
        
        // Display message if no results found
        if (tableModel.getRowCount() == 0) {
            JOptionPane.showMessageDialog(this, 
                "No books found matching: " + searchTerm,
                "Search Results", JOptionPane.INFORMATION_MESSAGE);
        }
    }
    
    /**
     * Show all books in the table
     */
    private void showAllBooks() {
        tableModel.setRowCount(0);
        
        for (Object[] row : originalData) {
            tableModel.addRow(row);
        }
    }
    
    /**
     * Main method - Entry point of the program
     */
    public static void main(String[] args) {
        // Set look and feel to system default
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        // Create and display the frame
        SwingUtilities.invokeLater(() -> {
            Swing_LibrarySearch searchApp = new Swing_LibrarySearch();
            searchApp.setVisible(true);
        });
    }
}
