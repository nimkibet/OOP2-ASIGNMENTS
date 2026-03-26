/**
 * Swing_HotelBooking.java
 * 
 * A Swing-based hotel booking application with:
 * - JTabbedPane with Booking and Rooms tabs
 * - Rooms tab: JTable showing room status
 * - Booking tab: Update room status via "Book Now" button
 * - Receipt generation in JDialog
 * 

 */
import javax.swing.*;           // Import Swing components
import javax.swing.table.*;      // Import table components
import java.awt.*;              // Import AWT components
import java.awt.event.*;        // Import event handling

public class Swing_HotelBooking extends JFrame {
    
    // Room data - 5 floors x 10 rooms
    private Object[][] roomData;
    private String[] columnNames = {"Room No.", "Floor", "Type", "Price (KES)", "Status"};
    private DefaultTableModel tableModel;
    private JTable table;
    
    // Booking components
    private JTextField txtRoomNumber, txtGuestName, txtNights;
    private JComboBox<String> cmbRoomType;
    private JButton btnBook, btnCheckIn;
    
    /**
     * Constructor - Sets up the GUI
     */
    public Swing_HotelBooking() {
        // Set frame properties
        setTitle("Hotel Booking System");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        // Initialize room data
        initializeRoomData();
        
        // Create tabbed pane
        JTabbedPane tabbedPane = new JTabbedPane();
        
        // Add Booking tab
        tabbedPane.addTab("Booking", createBookingPanel());
        
        // Add Rooms tab
        tabbedPane.addTab("Rooms", createRoomsPanel());
        
        // Add tabbed pane to frame
        add(tabbedPane);
    }
    
    /**
     * Initialize room data
     */
    private void initializeRoomData() {
        roomData = new Object[50][5];  // 50 rooms (5 floors x 10 rooms)
        
        String[] roomTypes = {"Standard", "Deluxe", "Suite"};
        int[] prices = {5000, 8000, 15000};
        
        int index = 0;
        for (int floor = 1; floor <= 5; floor++) {
            for (int room = 1; room <= 10; room++) {
                int roomNum = floor * 100 + room;
                int typeIndex = Math.min((room - 1) / 3, 2);  // Distribute room types (0, 1, or 2)
                
                roomData[index][0] = roomNum;
                roomData[index][1] = floor;
                roomData[index][2] = roomTypes[typeIndex];
                roomData[index][3] = prices[typeIndex];
                roomData[index][4] = "Available";
                
                index++;
            }
        }
    }
    
    /**
     * Create Booking Panel
     */
    private JPanel createBookingPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Create form panel
        JPanel formPanel = new JPanel(new GridLayout(5, 2, 10, 10));
        
        // Room Number
        formPanel.add(new JLabel("Room Number:"));
        txtRoomNumber = new JTextField();
        formPanel.add(txtRoomNumber);
        
        // Guest Name
        formPanel.add(new JLabel("Guest Name:"));
        txtGuestName = new JTextField();
        formPanel.add(txtGuestName);
        
        // Room Type
        formPanel.add(new JLabel("Room Type:"));
        cmbRoomType = new JComboBox<>(new String[]{"Standard", "Deluxe", "Suite"});
        formPanel.add(cmbRoomType);
        
        // Number of Nights
        formPanel.add(new JLabel("Number of Nights:"));
        txtNights = new JTextField();
        formPanel.add(txtNights);
        
        // Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        btnBook = new JButton("Book Now");
        btnCheckIn = new JButton("Check In");
        
        btnBook.setPreferredSize(new Dimension(120, 35));
        btnCheckIn.setPreferredSize(new Dimension(120, 35));
        
        buttonPanel.add(btnBook);
        buttonPanel.add(btnCheckIn);
        
        // Add event listeners
        btnBook.addActionListener(e -> handleBooking());
        btnCheckIn.addActionListener(e -> handleCheckIn());
        
        // Create info panel
        JPanel infoPanel = new JPanel(new BorderLayout());
        infoPanel.add(formPanel, BorderLayout.NORTH);
        infoPanel.add(buttonPanel, BorderLayout.CENTER);
        
        // Add instructions
        JTextArea instructions = new JTextArea(
            "INSTRUCTIONS:\n\n" +
            "1. Enter Room Number (e.g., 101 for Floor 1, Room 1)\n" +
            "2. Enter Guest Name\n" +
            "3. Select Room Type\n" +
            "4. Enter Number of Nights\n" +
            "5. Click 'Book Now' to reserve the room\n" +
            "6. Click 'Check In' to generate receipt\n\n" +
            "Room Types:\n" +
            "  - Standard: KES 5,000/night\n" +
            "  - Deluxe:   KES 8,000/night\n" +
            "  - Suite:   KES 15,000/night"
        );
        instructions.setEditable(false);
        instructions.setBackground(new Color(240, 240, 240));
        
        panel.add(infoPanel, BorderLayout.NORTH);
        panel.add(new JScrollPane(instructions), BorderLayout.CENTER);
        
        return panel;
    }
    
    /**
     * Create Rooms Panel with table
     */
    private JPanel createRoomsPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Create table model
        tableModel = new DefaultTableModel(roomData, columnNames);
        table = new JTable(tableModel) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        // Set column widths
        table.getColumnModel().getColumn(0).setPreferredWidth(80);
        table.getColumnModel().getColumn(1).setPreferredWidth(50);
        table.getColumnModel().getColumn(2).setPreferredWidth(80);
        table.getColumnModel().getColumn(3).setPreferredWidth(100);
        table.getColumnModel().getColumn(4).setPreferredWidth(100);
        
        // Add table to scroll pane
        JScrollPane scrollPane = new JScrollPane(table);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        // Add legend
        JPanel legendPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        legendPanel.add(new JLabel("Legend: "));
        legendPanel.add(createLegendLabel("Available", Color.GREEN));
        legendPanel.add(createLegendLabel("Booked", Color.ORANGE));
        legendPanel.add(createLegendLabel("Occupied", Color.RED));
        
        panel.add(legendPanel, BorderLayout.SOUTH);
        
        return panel;
    }
    
    /**
     * Create legend label
     */
    private JLabel createLegendLabel(String text, Color color) {
        JLabel label = new JLabel(text);
        label.setOpaque(true);
        label.setBackground(color);
        label.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        label.setPreferredSize(new Dimension(80, 20));
        return label;
    }
    
    /**
     * Handle booking action
     */
    private void handleBooking() {
        String roomNumStr = txtRoomNumber.getText().trim();
        
        // Validate input
        if (roomNumStr.isEmpty() || txtGuestName.getText().trim().isEmpty() || 
            txtNights.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "Please fill all fields!", 
                "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        try {
            int roomNum = Integer.parseInt(roomNumStr);
            
            // Find and update room
            boolean found = false;
            for (int i = 0; i < tableModel.getRowCount(); i++) {
                int roomNumber = (int) tableModel.getValueAt(i, 0);
                String status = (String) tableModel.getValueAt(i, 4);
                
                if (roomNumber == roomNum) {
                    if (status.equals("Available")) {
                        tableModel.setValueAt("Booked", i, 4);
                        found = true;
                        
                        JOptionPane.showMessageDialog(this, 
                            "Room " + roomNum + " booked successfully!",
                            "Booking Confirmed", JOptionPane.INFORMATION_MESSAGE);
                        break;
                    } else {
                        JOptionPane.showMessageDialog(this, 
                            "Room " + roomNum + " is not available!", 
                            "Error", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                }
            }
            
            if (!found) {
                JOptionPane.showMessageDialog(this, 
                    "Room " + roomNum + " not found!", 
                    "Error", JOptionPane.ERROR_MESSAGE);
            }
            
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, 
                "Invalid room number!", 
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    /**
     * Handle check-in action - generates receipt in JDialog
     */
    private void handleCheckIn() {
        String roomNumStr = txtRoomNumber.getText().trim();
        
        if (roomNumStr.isEmpty() || txtGuestName.getText().trim().isEmpty() || 
            txtNights.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "Please fill all fields!", 
                "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        try {
            int roomNum = Integer.parseInt(roomNumStr);
            String guestName = txtGuestName.getText().trim();
            int nights = Integer.parseInt(txtNights.getText().trim());
            String roomType = (String) cmbRoomType.getSelectedItem();
            
            // Find room price
            int price = 0;
            switch (roomType) {
                case "Standard": price = 5000; break;
                case "Deluxe": price = 8000; break;
                case "Suite": price = 15000; break;
            }
            
            int total = price * nights;
            
            // Update room status to Occupied
            for (int i = 0; i < tableModel.getRowCount(); i++) {
                int roomNumber = (int) tableModel.getValueAt(i, 0);
                if (roomNumber == roomNum) {
                    tableModel.setValueAt("Occupied", i, 4);
                    break;
                }
            }
            
            // Show receipt dialog
            showReceiptDialog(roomNum, guestName, roomType, nights, price, total);
            
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, 
                "Invalid input!", 
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    /**
     * Show receipt dialog
     */
    private void showReceiptDialog(int roomNum, String guestName, String roomType, 
                                   int nights, int pricePerNight, int total) {
        JDialog receiptDialog = new JDialog(this, "Booking Receipt", true);
        receiptDialog.setSize(400, 350);
        receiptDialog.setLocationRelativeTo(this);
        
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Receipt content
        StringBuilder receipt = new StringBuilder();
        receipt.append("================================\n");
        receipt.append("       HOTEL RECEIPT\n");
        receipt.append("================================\n\n");
        receipt.append("Guest Name:    " + guestName + "\n");
        receipt.append("Room Number:   " + roomNum + "\n");
        receipt.append("Room Type:     " + roomType + "\n");
        receipt.append("Nights:        " + nights + "\n");
        receipt.append("--------------------------------\n");
        receipt.append("Price/Night:   KES " + pricePerNight + "\n");
        receipt.append("--------------------------------\n");
        receipt.append("TOTAL:         KES " + total + "\n");
        receipt.append("================================\n\n");
        receipt.append("Thank you for staying with us!\n");
        receipt.append("================================\n");
        
        JTextArea receiptText = new JTextArea(receipt.toString());
        receiptText.setEditable(false);
        receiptText.setFont(new Font("Monospaced", Font.PLAIN, 12));
        
        panel.add(new JScrollPane(receiptText), BorderLayout.CENTER);
        
        JButton btnClose = new JButton("Close");
        btnClose.addActionListener(e -> receiptDialog.dispose());
        
        JPanel btnPanel = new JPanel();
        btnPanel.add(btnClose);
        panel.add(btnPanel, BorderLayout.SOUTH);
        
        receiptDialog.add(panel);
        receiptDialog.setVisible(true);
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
            Swing_HotelBooking hotel = new Swing_HotelBooking();
            hotel.setVisible(true);
        });
    }
}
