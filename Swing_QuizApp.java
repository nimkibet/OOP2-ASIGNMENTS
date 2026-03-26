/**
 * Swing_QuizApp.java
 * 
 * A Swing-based quiz application with:
 * - 5 multiple choice questions loaded from array
 * - 60-second Swing Timer
 * - Score tracking
 * - Restart option
 * 

 */
import javax.swing.*;           // Import Swing components
import java.awt.*;              // Import AWT components
import java.awt.event.*;        // Import event handling
import javax.swing.Timer;       // Import Swing Timer

public class Swing_QuizApp extends JFrame implements ActionListener {
    
    // Quiz questions and answers
    private String[][] questions = {
        {
            "What is the capital of Kenya?",
            "A) Mombasa", "B) Nairobi", "C) Kisumu", "D) Nakuru", "B"
        },
        {
            "Which planet is known as the Red Planet?",
            "A) Venus", "B) Mars", "C) Jupiter", "D) Saturn", "B"
        },
        {
            "What is 15 + 27?",
            "A) 42", "B) 41", "C) 43", "D) 40", "A"
        },
        {
            "Who wrote 'Romeo and Juliet'?",
            "A) Charles Dickens", "B) William Shakespeare", 
            "C) Jane Austen", "D) Mark Twain", "B"
        },
        {
            "What is the largest ocean on Earth?",
            "A) Atlantic", "B) Indian", "C) Pacific", "D) Arctic", "C"
        }
    };
    
    // UI Components
    private JLabel lblQuestion, lblTimer, lblScore, lblQuestionNumber;
    private JRadioButton[] options;
    private ButtonGroup optionGroup;
    private JButton btnNext, btnSubmit, btnRestart;
    
    // Quiz state
    private int currentQuestion = 0;
    private int score = 0;
    private int timeRemaining = 60;
    private Timer timer;
    private boolean answered = false;
    
    /**
     * Constructor - Sets up the GUI
     */
    public Swing_QuizApp() {
        // Set frame properties
        setTitle("Quiz Application");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        // Create main panel
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Create header panel
        JPanel headerPanel = new JPanel(new BorderLayout());
        
        lblQuestionNumber = new JLabel("Question 1 of 5");
        lblQuestionNumber.setFont(new Font("Arial", Font.BOLD, 14));
        
        lblTimer = new JLabel("Time: 60s");
        lblTimer.setFont(new Font("Arial", Font.BOLD, 14));
        lblTimer.setForeground(Color.RED);
        
        lblScore = new JLabel("Score: 0");
        lblScore.setFont(new Font("Arial", Font.BOLD, 14));
        
        headerPanel.add(lblQuestionNumber, BorderLayout.WEST);
        headerPanel.add(lblTimer, BorderLayout.CENTER);
        headerPanel.add(lblScore, BorderLayout.EAST);
        
        mainPanel.add(headerPanel);
        mainPanel.add(Box.createVerticalStrut(15));
        
        // Question label
        lblQuestion = new JLabel();
        lblQuestion.setFont(new Font("Arial", Font.BOLD, 16));
        lblQuestion.setAlignmentX(Component.LEFT_ALIGNMENT);
        mainPanel.add(lblQuestion);
        mainPanel.add(Box.createVerticalStrut(15));
        
        // Options panel
        JPanel optionsPanel = new JPanel();
        optionsPanel.setLayout(new BoxLayout(optionsPanel, BoxLayout.Y_AXIS));
        optionsPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        // Create radio buttons for options
        options = new JRadioButton[4];
        optionGroup = new ButtonGroup();
        
        for (int i = 0; i < 4; i++) {
            options[i] = new JRadioButton();
            options[i].setFont(new Font("Arial", Font.PLAIN, 14));
            options[i].setAlignmentX(Component.LEFT_ALIGNMENT);
            optionGroup.add(options[i]);
            optionsPanel.add(options[i]);
            optionsPanel.add(Box.createVerticalStrut(5));
        }
        
        mainPanel.add(optionsPanel);
        mainPanel.add(Box.createVerticalStrut(20));
        
        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        
        btnNext = new JButton("Next Question");
        btnNext.setPreferredSize(new Dimension(150, 35));
        btnNext.addActionListener(this);
        
        btnSubmit = new JButton("Submit Quiz");
        btnSubmit.setPreferredSize(new Dimension(150, 35));
        btnSubmit.addActionListener(this);
        btnSubmit.setVisible(false);
        
        btnRestart = new JButton("Restart Quiz");
        btnRestart.setPreferredSize(new Dimension(150, 35));
        btnRestart.addActionListener(e -> restartQuiz());
        btnRestart.setVisible(false);
        
        buttonPanel.add(btnNext);
        buttonPanel.add(btnSubmit);
        buttonPanel.add(btnRestart);
        
        mainPanel.add(buttonPanel);
        
        // Add main panel to frame
        add(mainPanel);
        
        // Initialize timer
        timer = new Timer(1000, e -> {
            timeRemaining--;
            lblTimer.setText("Time: " + timeRemaining + "s");
            
            if (timeRemaining <= 0) {
                timer.stop();
                showResults();
            }
        });
        
        // Load first question
        loadQuestion(0);
        
        // Start timer
        timer.start();
    }
    
    /**
     * Load a question
     */
    private void loadQuestion(int questionIndex) {
        // Check if quiz is complete
        if (questionIndex >= questions.length) {
            showResults();
            return;
        }
        
        // Update question number label
        lblQuestionNumber.setText("Question " + (questionIndex + 1) + " of " + questions.length);
        
        // Get current question data
        String[] questionData = questions[questionIndex];
        
        // Set question text
        lblQuestion.setText(questionData[0]);
        
        // Set options
        for (int i = 0; i < 4; i++) {
            options[i].setText(questionData[i + 1]);
            options[i].setSelected(false);
            options[i].setEnabled(true);
        }
        
        // Reset answered flag
        answered = false;
        currentQuestion = questionIndex;
        
        // Update button visibility
        if (questionIndex == questions.length - 1) {
            btnNext.setVisible(false);
            btnSubmit.setVisible(true);
        } else {
            btnNext.setVisible(true);
            btnSubmit.setVisible(false);
        }
    }
    
    /**
     * Handle button clicks
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        
        if (e.getSource() == btnNext) {
            checkAnswer();
            loadQuestion(currentQuestion + 1);
            
        } else if (e.getSource() == btnSubmit) {
            checkAnswer();
            timer.stop();
            showResults();
        }
    }
    
    /**
     * Check the selected answer
     */
    private void checkAnswer() {
        if (answered) return;
        
        String correctAnswer = questions[currentQuestion][5];
        String selectedAnswer = null;
        
        // Find selected option
        for (int i = 0; i < 4; i++) {
            if (options[i].isSelected()) {
                selectedAnswer = String.valueOf((char)('A' + i));
                break;
            }
        }
        
        // Check if correct
        if (selectedAnswer != null && selectedAnswer.equals(correctAnswer)) {
            score += 20;  // Each question worth 20 points
            lblScore.setText("Score: " + score);
        }
        
        // Highlight correct answer
        for (int i = 0; i < 4; i++) {
            options[i].setEnabled(false);
            if (String.valueOf((char)('A' + i)).equals(correctAnswer)) {
                options[i].setForeground(Color.GREEN);
            }
        }
        
        answered = true;
    }
    
    /**
     * Show quiz results
     */
    private void showResults() {
        // Stop timer if not already stopped
        if (timer.isRunning()) {
            timer.stop();
        }
        
        // Disable all options
        for (JRadioButton option : options) {
            option.setEnabled(false);
        }
        
        // Hide buttons
        btnNext.setVisible(false);
        btnSubmit.setVisible(false);
        
        // Show restart button
        btnRestart.setVisible(true);
        
        // Display result
        String message;
        if (score >= 80) {
            message = "Excellent! Your score: " + score + "/100";
        } else if (score >= 60) {
            message = "Good job! Your score: " + score + "/100";
        } else if (score >= 40) {
            message = "Keep practicing! Your score: " + score + "/100";
        } else {
            message = "Try again! Your score: " + score + "/100";
        }
        
        lblQuestion.setText("Quiz Completed!");
        
        // Show result dialog
        int option = JOptionPane.showOptionDialog(this, 
            message + "\n\nWould you like to restart the quiz?", 
            "Quiz Results", 
            JOptionPane.YES_NO_OPTION, 
            JOptionPane.INFORMATION_MESSAGE, 
            null, 
            new String[]{"Restart", "Exit"}, 
            "Restart");
        
        if (option == JOptionPane.YES_OPTION) {
            restartQuiz();
        }
    }
    
    /**
     * Restart the quiz
     */
    private void restartQuiz() {
        // Reset variables
        currentQuestion = 0;
        score = 0;
        timeRemaining = 60;
        answered = false;
        
        // Reset UI
        lblScore.setText("Score: 0");
        lblTimer.setText("Time: 60s");
        lblTimer.setForeground(Color.RED);
        
        for (JRadioButton option : options) {
            option.setForeground(Color.BLACK);
            option.setEnabled(true);
            option.setSelected(false);
        }
        
        // Show/hide buttons
        btnRestart.setVisible(false);
        btnNext.setVisible(true);
        btnSubmit.setVisible(false);
        
        // Load first question
        loadQuestion(0);
        
        // Restart timer
        timer.start();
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
            Swing_QuizApp quiz = new Swing_QuizApp();
            quiz.setVisible(true);
        });
    }
}
