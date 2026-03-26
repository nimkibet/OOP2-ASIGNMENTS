/**
 * OOP_Hospital.java
 * 
 * This program demonstrates Object-Oriented Programming with hospital management.
 * Features:
 * - Patient class: represents a patient with id, name, diagnosis
 * - HospitalWard class: manages patients (max 20)
 * - Methods: admit, discharge, update diagnosis
 * 

 */

/**
 * Patient class - represents a patient in the hospital
 */
class Patient {
    
    // Private attributes
    private String patientId;
    private String patientName;
    private int age;
    private String diagnosis;
    private String admissionDate;
    private boolean isAdmitted;
    
    /**
     * Constructor - Initialize a new patient
     */
    public Patient(String patientId, String patientName, int age, String diagnosis) {
        this.patientId = patientId;
        this.patientName = patientName;
        this.age = age;
        this.diagnosis = diagnosis;
        this.admissionDate = java.time.LocalDate.now().toString();
        this.isAdmitted = true;
    }
    
    // Getter methods
    public String getPatientId() {
        return patientId;
    }
    
    public String getPatientName() {
        return patientName;
    }
    
    public int getAge() {
        return age;
    }
    
    public String getDiagnosis() {
        return diagnosis;
    }
    
    public String getAdmissionDate() {
        return admissionDate;
    }
    
    public boolean isAdmitted() {
        return isAdmitted;
    }
    
    // Setter methods
    public void setPatientId(String patientId) {
        this.patientId = patientId;
    }
    
    public void setPatientName(String patientName) {
        this.patientName = patientName;
    }
    
    public void setAge(int age) {
        this.age = age;
    }
    
    public void setDiagnosis(String diagnosis) {
        this.diagnosis = diagnosis;
    }
    
    public void setAdmitted(boolean admitted) {
        isAdmitted = admitted;
    }
    
    /**
     * Update patient's diagnosis
     */
    public void updateDiagnosis(String newDiagnosis) {
        this.diagnosis = newDiagnosis;
        System.out.println("Diagnosis updated for patient " + patientName);
    }
    
    /**
     * Discharge the patient
     */
    public void discharge() {
        isAdmitted = false;
        System.out.println("Patient " + patientName + " has been discharged.");
    }
    
    /**
     * Display patient information
     */
    public void displayPatient() {
        System.out.printf("ID: %-5s Name: %-15s Age: %d%n", 
                         patientId, patientName, age);
        System.out.printf("Diagnosis: %s%n", diagnosis);
        System.out.printf("Admission Date: %s%n", admissionDate);
        System.out.printf("Status: %s%n", isAdmitted ? "Admitted" : "Discharged");
    }
}

/**
 * HospitalWard class - manages collection of patients
 */
class HospitalWard {
    
    // Array to store patients (max 20)
    private Patient[] patients;
    private int patientCount;
    private static final int MAX_PATIENTS = 20;
    
    /**
     * Constructor - Initialize the hospital ward
     */
    public HospitalWard() {
        patients = new Patient[MAX_PATIENTS];
        patientCount = 0;
    }
    
    /**
     * Admit a new patient
     * @return true if successful, false if ward is full
     */
    public boolean admitPatient(String patientId, String patientName, int age, String diagnosis) {
        if (patientCount < MAX_PATIENTS) {
            patients[patientCount] = new Patient(patientId, patientName, age, diagnosis);
            patientCount++;
            System.out.println("Patient " + patientName + " has been admitted.");
            return true;
        } else {
            System.out.println("Ward is full! Cannot admit more patients.");
            return false;
        }
    }
    
    /**
     * Find patient by ID
     */
    private Patient findPatient(String patientId) {
        for (int i = 0; i < patientCount; i++) {
            if (patients[i].getPatientId().equalsIgnoreCase(patientId)) {
                return patients[i];
            }
        }
        return null;
    }
    
    /**
     * Discharge a patient
     * @return true if successful, false otherwise
     */
    public boolean dischargePatient(String patientId) {
        Patient patient = findPatient(patientId);
        
        if (patient != null) {
            if (patient.isAdmitted()) {
                patient.discharge();
                return true;
            } else {
                System.out.println("Patient is already discharged!");
                return false;
            }
        } else {
            System.out.println("Patient not found!");
            return false;
        }
    }
    
    /**
     * Update diagnosis for a patient
     * @return true if successful, false otherwise
     */
    public boolean updateDiagnosis(String patientId, String newDiagnosis) {
        Patient patient = findPatient(patientId);
        
        if (patient != null) {
            if (patient.isAdmitted()) {
                patient.updateDiagnosis(newDiagnosis);
                return true;
            } else {
                System.out.println("Cannot update - patient is not admitted!");
                return false;
            }
        } else {
            System.out.println("Patient not found!");
            return false;
        }
    }
    
    /**
     * List all patients in the ward
     */
    public void listPatients() {
        System.out.println("\n========================================");
        System.out.println("         HOSPITAL WARD PATIENTS");
        System.out.println("========================================");
        
        if (patientCount == 0) {
            System.out.println("No patients in the ward!");
        } else {
            for (int i = 0; i < patientCount; i++) {
                System.out.println("----- Patient " + (i + 1) + " -----");
                patients[i].displayPatient();
                System.out.println();
            }
        }
        
        System.out.println("========================================");
        System.out.println("Total Patients: " + patientCount + "/" + MAX_PATIENTS);
        System.out.println("Available Beds: " + (MAX_PATIENTS - patientCount));
    }
    
    /**
     * List only admitted patients
     */
    public void listAdmittedPatients() {
        System.out.println("\n========================================");
        System.out.println("      CURRENTLY ADMITTED PATIENTS");
        System.out.println("========================================");
        
        boolean found = false;
        for (int i = 0; i < patientCount; i++) {
            if (patients[i].isAdmitted()) {
                patients[i].displayPatient();
                System.out.println();
                found = true;
            }
        }
        
        if (!found) {
            System.out.println("No patients currently admitted!");
        }
        
        System.out.println("========================================");
    }
    
    /**
     * Get the number of patients
     */
    public int getPatientCount() {
        return patientCount;
    }
}

/**
 * Main class - Demonstrates the Hospital Management System
 */
public class OOP_Hospital {
    
    public static void main(String[] args) {
        
        // Create a hospital ward
        HospitalWard ward = new HospitalWard();
        
        // Admit some patients
        System.out.println("=== ADMITTING PATIENTS ===");
        ward.admitPatient("P001", "John Smith", 45, "Flu");
        ward.admitPatient("P002", "Mary Johnson", 32, "Broken Leg");
        ward.admitPatient("P003", "David Brown", 58, "Heart Disease");
        ward.admitPatient("P004", "Sarah Wilson", 28, "Appendicitis");
        ward.admitPatient("P005", "Michael Lee", 65, "Diabetes");
        
        // List all patients
        ward.listPatients();
        
        // Update diagnosis
        System.out.println("\n=== UPDATING DIAGNOSIS ===");
        ward.updateDiagnosis("P001", "Pneumonia");
        ward.updateDiagnosis("P003", "Heart Condition - Monitoring Required");
        
        // Discharge a patient
        System.out.println("\n=== DISCHARGING PATIENTS ===");
        ward.dischargePatient("P002");
        ward.dischargePatient("P007");  // Should fail - not found
        
        // List admitted patients
        ward.listAdmittedPatients();
        
        // List all patients again
        ward.listPatients();
    }
}
