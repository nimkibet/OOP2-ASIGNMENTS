/**
 * Swing_Calculator.java
 * 
 * A Swing-based calculator with:
 * - Basic arithmetic operations (+, -, x, ÷, =)
 * - Decimal point support
 * - Clear (C) button
 * - Division by zero error handling
 * 

 */
import javax.swing.*;           // Import Swing components
import java.awt.*;              // Import AWT components
import java.awt.event.*;        // Import event handling

public class Swing_Calculator extends JFrame implements ActionListener {
    
    // Display field
    private JTextField display;
    
    // Calculator state variables
    private double firstOperand = 0;
    private double secondOperand = 0;
    private String operator = "";
    private boolean isOperatorClicked = false;
    private boolean isDecimalClicked = false;
    
    // Buttons
    private JButton[] numberButtons;
    private JButton btnPlus, btnMinus, btnMultiply, btnDivide, btnEquals, btnClear;
    private JButton btnDecimal, btnNegative;
    
    /**
     * Constructor - Sets up the calculator GUI
     */
    public Swing_Calculator() {
        // Set frame properties
        setTitle("Calculator");
        setSize(350, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        
        // Create main panel
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Create display
        display = new JTextField("0");
        display.setFont(new Font("Arial", Font.BOLD, 24));
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setEditable(false);
        display.setPreferredSize(new Dimension(300, 50));
        mainPanel.add(display);
        mainPanel.add(Box.createVerticalStrut(10));
        
        // Create button panel with GridLayout
        JPanel buttonPanel = new JPanel(new GridLayout(5, 4, 5, 5));
        
        // Initialize number buttons (0-9)
        numberButtons = new JButton[10];
        for (int i = 0; i <= 9; i++) {
            numberButtons[i] = new JButton(String.valueOf(i));
            numberButtons[i].setFont(new Font("Arial", Font.BOLD, 18));
            numberButtons[i].setPreferredSize(new Dimension(60, 50));
        }
        
        // Initialize operator buttons
        btnClear = new JButton("C");
        btnPlus = new JButton("+");
        btnMinus = new JButton("-");
        btnMultiply = new JButton("x");
        btnDivide = new JButton("÷");
        btnEquals = new JButton("=");
        btnDecimal = new JButton(".");
        btnNegative = new JButton("±");
        
        // Set font for all buttons
        Font btnFont = new Font("Arial", Font.BOLD, 18);
        btnPlus.setFont(btnFont);
        btnMinus.setFont(btnFont);
        btnMultiply.setFont(btnFont);
        btnDivide.setFont(btnFont);
        btnEquals.setFont(btnFont);
        btnClear.setFont(btnFont);
        btnDecimal.setFont(btnFont);
        btnNegative.setFont(btnFont);
        
        // Add action listeners to all buttons
        for (int i = 0; i <= 9; i++) {
            numberButtons[i].addActionListener(this);
        }
        btnPlus.addActionListener(this);
        btnMinus.addActionListener(this);
        btnMultiply.addActionListener(this);
        btnDivide.addActionListener(this);
        btnEquals.addActionListener(this);
        btnClear.addActionListener(this);
        btnDecimal.addActionListener(this);
        btnNegative.addActionListener(this);
        
        // Add buttons to panel in calculator layout
        buttonPanel.add(btnClear);
        buttonPanel.add(btnNegative);
        buttonPanel.add(btnDivide);
        buttonPanel.add(btnMultiply);
        
        buttonPanel.add(numberButtons[7]);
        buttonPanel.add(numberButtons[8]);
        buttonPanel.add(numberButtons[9]);
        buttonPanel.add(btnMinus);
        
        buttonPanel.add(numberButtons[4]);
        buttonPanel.add(numberButtons[5]);
        buttonPanel.add(numberButtons[6]);
        buttonPanel.add(btnPlus);
        
        buttonPanel.add(numberButtons[1]);
        buttonPanel.add(numberButtons[2]);
        buttonPanel.add(numberButtons[3]);
        buttonPanel.add(btnEquals);
        
        buttonPanel.add(new JLabel());  // Empty space
        buttonPanel.add(numberButtons[0]);
        buttonPanel.add(btnDecimal);
        buttonPanel.add(new JLabel());  // Empty space
        
        mainPanel.add(buttonPanel);
        
        // Add main panel to frame
        add(mainPanel);
    }
    
    /**
     * Handle button click events
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        
        // Handle number buttons
        for (int i = 0; i <= 9; i++) {
            if (e.getSource() == numberButtons[i]) {
                handleNumberButton(String.valueOf(i));
                return;
            }
        }
        
        // Handle operator buttons
        if (e.getSource() == btnPlus) {
            handleOperatorButton("+");
        } else if (e.getSource() == btnMinus) {
            handleOperatorButton("-");
        } else if (e.getSource() == btnMultiply) {
            handleOperatorButton("x");
        } else if (e.getSource() == btnDivide) {
            handleOperatorButton("÷");
        } else if (e.getSource() == btnEquals) {
            handleEqualsButton();
        } else if (e.getSource() == btnClear) {
            handleClearButton();
        } else if (e.getSource() == btnDecimal) {
            handleDecimalButton();
        } else if (e.getSource() == btnNegative) {
            handleNegativeButton();
        }
    }
    
    /**
     * Handle number button click
     */
    private void handleNumberButton(String number) {
        if (isOperatorClicked) {
            display.setText(number);
            isOperatorClicked = false;
        } else {
            String currentText = display.getText();
            if (currentText.equals("0")) {
                display.setText(number);
            } else {
                display.setText(currentText + number);
            }
        }
    }
    
    /**
     * Handle operator button click
     */
    private void handleOperatorButton(String op) {
        firstOperand = Double.parseDouble(display.getText());
        operator = op;
        isOperatorClicked = true;
        isDecimalClicked = false;
    }
    
    /**
     * Handle equals button click
     */
    private void handleEqualsButton() {
        try {
            secondOperand = Double.parseDouble(display.getText());
            double result = 0;
            
            switch (operator) {
                case "+":
                    result = firstOperand + secondOperand;
                    break;
                case "-":
                    result = firstOperand - secondOperand;
                    break;
                case "x":
                    result = firstOperand * secondOperand;
                    break;
                case "÷":
                    // Division by zero check
                    if (secondOperand == 0) {
                        JOptionPane.showMessageDialog(this, 
                            "Error: Cannot divide by zero!", 
                            "Division Error", 
                            JOptionPane.ERROR_MESSAGE);
                        handleClearButton();
                        return;
                    }
                    result = firstOperand / secondOperand;
                    break;
                default:
                    return;
            }
            
            // Format result to remove unnecessary decimal places
            if (result == Math.floor(result) && !Double.isInfinite(result)) {
                display.setText(String.valueOf((int)result));
            } else {
                display.setText(String.valueOf(result));
            }
            
            operator = "";
            
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, 
                "Invalid input!", 
                "Error", 
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    /**
     * Handle clear button click
     */
    private void handleClearButton() {
        display.setText("0");
        firstOperand = 0;
        secondOperand = 0;
        operator = "";
        isOperatorClicked = false;
        isDecimalClicked = false;
    }
    
    /**
     * Handle decimal button click
     */
    private void handleDecimalButton() {
        if (!isDecimalClicked) {
            if (isOperatorClicked) {
                display.setText("0.");
                isOperatorClicked = false;
            } else {
                display.setText(display.getText() + ".");
            }
            isDecimalClicked = true;
        }
    }
    
    /**
     * Handle negative/positive toggle button
     */
    private void handleNegativeButton() {
        try {
            double value = Double.parseDouble(display.getText());
            value = -value;
            
            if (value == Math.floor(value)) {
                display.setText(String.valueOf((int)value));
            } else {
                display.setText(String.valueOf(value));
            }
        } catch (NumberFormatException ex) {
            // Do nothing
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
            Swing_Calculator calculator = new Swing_Calculator();
            calculator.setVisible(true);
        });
    }
}
