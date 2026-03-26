/**
 * OOP_StudentGradeSystem.java
 * 
 * This program demonstrates Object-Oriented Programming with student grade management.
 * Features:
 * - Student class: id, name, marks array (size 5)
 * - Methods: calculateTotal(), calculateAverage(), getGrade()
 * - Main finds student with highest average
 * 

 */

/**
 * Student class - represents a student with marks
 */
class Student {
    
    // Private attributes
    private String id;
    private String name;
    private double[] marks;
    private static final int NUM_SUBJECTS = 5;
    
    /**
     * Constructor - Initialize a new student
     */
    public Student(String id, String name) {
        this.id = id;
        this.name = name;
        this.marks = new double[NUM_SUBJECTS];
    }
    
    // Getter methods
    public String getId() {
        return id;
    }
    
    public String getName() {
        return name;
    }
    
    public double[] getMarks() {
        return marks;
    }
    
    // Setter methods
    public void setId(String id) {
        this.id = id;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    /**
     * Set marks for a specific subject
     */
    public void setMark(int subjectIndex, double mark) {
        if (subjectIndex >= 0 && subjectIndex < NUM_SUBJECTS) {
            marks[subjectIndex] = mark;
        }
    }
    
    /**
     * Calculate total marks
     * @return Total of all marks
     */
    public double calculateTotal() {
        double total = 0;
        for (int i = 0; i < NUM_SUBJECTS; i++) {
            total += marks[i];
        }
        return total;
    }
    
    /**
     * Calculate average marks
     * @return Average of all marks
     */
    public double calculateAverage() {
        return calculateTotal() / NUM_SUBJECTS;
    }
    
    /**
     * Get grade based on average marks
     * A >= 80, B >= 60, C >= 50, F < 50
     * @return Grade character
     */
    public char getGrade() {
        double average = calculateAverage();
        
        if (average >= 80) {
            return 'A';
        } else if (average >= 60) {
            return 'B';
        } else if (average >= 50) {
            return 'C';
        } else {
            return 'F';
        }
    }
    
    /**
     * Display student information and results
     */
    public void displayStudentInfo() {
        System.out.println("Student ID: " + id);
        System.out.println("Student Name: " + name);
        System.out.print("Marks: ");
        for (int i = 0; i < NUM_SUBJECTS; i++) {
            System.out.print(marks[i] + " ");
        }
        System.out.println();
        System.out.printf("Total: %.2f%n", calculateTotal());
        System.out.printf("Average: %.2f%n", calculateAverage());
        System.out.println("Grade: " + getGrade());
    }
}

/**
 * Main class - Demonstrates the Student Grade System
 */
public class OOP_StudentGradeSystem {
    
    public static void main(String[] args) {
        
        // Create array of students
        Student[] students = new Student[5];
        
        // Initialize students with sample data
        // Student 1
        students[0] = new Student("S001", "Alice");
        students[0].setMark(0, 85);
        students[0].setMark(1, 90);
        students[0].setMark(2, 78);
        students[0].setMark(3, 88);
        students[0].setMark(4, 92);
        
        // Student 2
        students[1] = new Student("S002", "Bob");
        students[1].setMark(0, 65);
        students[1].setMark(1, 70);
        students[1].setMark(2, 60);
        students[1].setMark(3, 72);
        students[1].setMark(4, 68);
        
        // Student 3
        students[2] = new Student("S003", "Charlie");
        students[2].setMark(0, 45);
        students[2].setMark(1, 50);
        students[2].setMark(2, 55);
        students[2].setMark(3, 48);
        students[2].setMark(4, 52);
        
        // Student 4
        students[3] = new Student("S004", "Diana");
        students[3].setMark(0, 95);
        students[3].setMark(1, 92);
        students[3].setMark(2, 88);
        students[3].setMark(3, 90);
        students[3].setMark(4, 94);
        
        // Student 5
        students[4] = new Student("S005", "Eve");
        students[4].setMark(0, 72);
        students[4].setMark(1, 75);
        students[4].setMark(2, 70);
        students[4].setMark(3, 68);
        students[4].setMark(4, 74);
        
        // Display all students
        System.out.println("========================================");
        System.out.println("       STUDENT GRADE SYSTEM");
        System.out.println("========================================\n");
        
        for (int i = 0; i < students.length; i++) {
            System.out.println("----- Student " + (i + 1) + " -----");
            students[i].displayStudentInfo();
            System.out.println();
        }
        
        // Find student with highest average
        Student topStudent = students[0];
        double highestAverage = students[0].calculateAverage();
        
        for (int i = 1; i < students.length; i++) {
            if (students[i].calculateAverage() > highestAverage) {
                highestAverage = students[i].calculateAverage();
                topStudent = students[i];
            }
        }
        
        // Display top student
        System.out.println("========================================");
        System.out.println("     STUDENT WITH HIGHEST AVERAGE");
        System.out.println("========================================");
        System.out.println("Name: " + topStudent.getName());
        System.out.println("ID: " + topStudent.getId());
        System.out.printf("Average: %.2f%n", highestAverage);
        System.out.println("Grade: " + topStudent.getGrade());
        System.out.println("========================================");
    }
}
