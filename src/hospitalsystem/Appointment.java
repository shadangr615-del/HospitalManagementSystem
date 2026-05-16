
package hospitalsystem;

public class Appointment implements Displayable {
    
    // ربط الكلاسات ببعضها (Composition / Association)
    private Doctor doctor;
    private Patient patient;
    private String date;

    // Constructor
    public Appointment(Doctor doctor, Patient patient, String date) {
        this.doctor = doctor;
        this.patient = patient;
        this.date = date;
    }

    // Getters and Setters
    public Doctor getDoctor() {
        return doctor;
    }

    public void setDoctor(Doctor doctor) {
        this.doctor = doctor;
    }

    public Patient getPatient() {
        return patient;
    }

    public void setPatient(Patient patient) {
        this.patient = patient;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    // برمجة دالة العرض للموعد كامل تفاصيله
    @Override
    public void displayInfo() {
        System.out.println("=== Appointment Schedule ===");
        System.out.println("Date: " + date);
        System.out.println("Doctor: Dr. " + doctor.getName() + " (" + doctor.getSpecialty() + ")");
        System.out.println("Patient: " + patient.getName() + " (Condition: " + patient.getMedicalCondition() + ")");
        System.out.println("----------------------------");
    }
}