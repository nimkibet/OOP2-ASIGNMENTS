/**
 * Swing_StudentRegistration.java
 * 
 * A Swing-based student registration form with:
 * - GridLayout/BorderLayout
 * - JTextField for ID and Name
 * - JComboBox for Department
 * - JRadioButtons for Gender
 * - JCheckBox for Hostel
 * - JTextArea for displaying registration info
 * - Register button to display info
 * - Clear button to reset fields
 * - Input validation
 * 

 */
import javax.swing.*;           // Import Swing components
import java.awt.*;              // Import AWT components
import java.awt.event.*;        // Import event handling

public class Swing_StudentRegistration extends JFrame implements ActionListener {
    
    // UI Components
    private JLabel lblId, lblName, lblCourse, lblYear, lblDepartment, lblGender, lblHostel;
    private JTextField txtId, txtName, txtCourse;
    private JComboBox<String> cmbYear, cmbDepartment;
    private JRadioButton radMale, radFemale;
    private ButtonGroup genderGroup;
    private JCheckBox chkHostel;
    private JTextArea txtOutput;
    private JButton btnRegister, btnClear;
    
    // Department options
    private String[] departments = {"Computer Science", "Information Technology", "Business", "Engineering", "Arts"};
    
    // Year options
    private String[] years = {"Year 1", "Year 2", "Year 3", "Year 4"};
    
    /**
     * Constructor - Sets up the GUI
     */
    public Swing_StudentRegistration() {
        // Set frame properties
        setTitle("Student Registration Form");
        setSize(600, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        // Create main panel with BorderLayout
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Create form panel with GridLayout
        JPanel formPanel = new JPanel(new GridLayout(8, 2, 10, 10));
        
        // Initialize components
        // ID Field
        lblId = new JLabel("Student ID:");
        txtId = new JTextField(10);
        formPanel.add(lblId);
        formPanel.add(txtId);
        
        // Name Field
        lblName = new JLabel("Student Name:");
        txtName = new JTextField(10);
        formPanel.add(lblName);
        formPanel.add(txtName);
        
        // Course Field
        lblCourse = new JLabel("Course:");
        txtCourse = new JTextField(10);
        formPanel.add(lblCourse);
        formPanel.add(txtCourse);
        
        // Year ComboBox
        lblYear = new JLabel("Year:");
        cmbYear = new JComboBox<>(years);
        cmbYear.setSelectedIndex(0);
        formPanel.add(lblYear);
        formPanel.add(cmbYear);
        
        // Department ComboBox
        lblDepartment = new JLabel("Department:");
        cmbDepartment = new JComboBox<>(departments);
        cmbDepartment.setSelectedIndex(0);
        formPanel.add(lblDepartment);
        formPanel.add(cmbDepartment);
        
        // Gender RadioButtons
        lblGender = new JLabel("Gender:");
        JPanel genderPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        radMale = new JRadioButton("Male");
        radFemale = new JRadioButton("Female");
        genderGroup = new ButtonGroup();
        genderGroup.add(radMale);
        genderGroup.add(radFemale);
        genderPanel.add(radMale);
        genderPanel.add(radFemale);
        radMale.setSelected(true);  // Default selection
        formPanel.add(lblGender);
        formPanel.add(genderPanel);
        
        // Hostel CheckBox
        lblHostel = new JLabel("Hostel Required:");
        chkHostel = new JCheckBox("Yes, I need hostel accommodation");
        formPanel.add(lblHostel);
        formPanel.add(chkHostel);
        
        // Add form panel to main panel
        mainPanel.add(formPanel, BorderLayout.NORTH);
        
        // Create button panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        btnRegister = new JButton("Register");
        btnClear = new JButton("Clear");
        btnRegister.setPreferredSize(new Dimension(120, 30));
        btnClear.setPreferredSize(new Dimension(120, 30));
        buttonPanel.add(btnRegister);
        buttonPanel.add(btnClear);
        mainPanel.add(buttonPanel, BorderLayout.CENTER);
        
        // Create output text area
        JPanel outputPanel = new JPanel(new BorderLayout());
        outputPanel.setBorder(BorderFactory.createTitledBorder("Registration Details"));
        txtOutput = new JTextArea(10, 50);
        txtOutput.setEditable(false);
        txtOutput.setLineWrap(true);
        txtOutput.setWrapStyleWord(true);
        JScrollPane scrollPane = new JScrollPane(txtOutput);
        outputPanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(outputPanel, BorderLayout.SOUTH);
        
        // Add main panel to frame
        add(mainPanel);
        
        // Register event listeners
        btnRegister.addActionListener(this);
        btnClear.addActionListener(this);
    }
    
    /**
     * Handle button click events
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        
        if (e.getSource() == btnRegister) {
            // Validate and register
            if (validateInputs()) {
                displayRegistrationInfo();
            }
        } else if (e.getSource() == btnClear) {
            // Clear all fields
            clearFields();
        }
    }
    
    /**
     * Validate input fields
     */
    private boolean validateInputs() {
        // Check if ID is empty
        if (txtId.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter Student ID", 
                                         "Validation Error", JOptionPane.ERROR_MESSAGE);
            txtId.requestFocus();
            return false;
        }
        
        // Check if Name is empty
        if (txtName.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter Student Name", 
                                         "Validation Error", JOptionPane.ERROR_MESSAGE);
            txtName.requestFocus();
            return false;
        }
        
        // Check if Course is empty
        if (txtCourse.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter Course", 
                                         "Validation Error", JOptionPane.ERROR_MESSAGE);
            txtCourse.requestFocus();
            return false;
        }
        
        return true;
    }
    
    /**
     * Display registration information in the text area
     */
    private void displayRegistrationInfo() {
        StringBuilder sb = new StringBuilder();
        
        sb.append("========================================\n");
        sb.append("      STUDENT REGISTRATION CONFIRMATION\n");
        sb.append("========================================\n\n");
        sb.append("Student ID:     ").append(txtId.getText()).append("\n");
        sb.append("Student Name:   ").append(txtName.getText()).append("\n");
        sb.append("Course:         ").append(txtCourse.getText()).append("\n");
        sb.append("Year:           ").append(cmbYear.getSelectedItem()).append("\n");
        sb.append("Department:     ").append(cmbDepartment.getSelectedItem()).append("\n");
        
        // Get selected gender
        String gender = radMale.isSelected() ? "Male" : "Female";
        sb.append("Gender:         ").append(gender).append("\n");
        
        // Get hostel status
        String hostel = chkHostel.isSelected() ? "Yes" : "No";
        sb.append("Hostel:         ").append(hostel).append("\n");
        
        sb.append("\n========================================\n");
        sb.append("Registration Successful!\n");
        sb.append("========================================\n");
        
        txtOutput.setText(sb.toString());
        
        JOptionPane.showMessageDialog(this, "Registration Successful!", 
                                     "Success", JOptionPane.INFORMATION_MESSAGE);
    }
    
    /**
     * Clear all input fields
     */
    private void clearFields() {
        txtId.setText("");
        txtName.setText("");
        txtCourse.setText("");
        cmbYear.setSelectedIndex(0);
        cmbDepartment.setSelectedIndex(0);
        radMale.setSelected(true);
        chkHostel.setSelected(false);
        txtOutput.setText("");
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
            Swing_StudentRegistration frame = new Swing_StudentRegistration();
            frame.setVisible(true);
        });
    }
}
