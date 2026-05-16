
package hospitalsystem;
public class Patient extends Person {
    
    // Encapsulation: المتغير private
    private String medicalCondition;

    // Constructor
    public Patient(int id, String name, int age, String medicalCondition) {
        super(id, name, age); // استدعاء بيانات الأب
        this.medicalCondition = medicalCondition;
    }

    // Getter and Setter للحالة المرضية
    public String getMedicalCondition() {
        return medicalCondition;
    }

    public void setMedicalCondition(String medicalCondition) {
        this.medicalCondition = medicalCondition;
    }

    // برمجة ميثود العرض الخاصة بالمريض (Method Overriding)
    @Override
    public void displayInfo() {
        System.out.println("=== Patient Details ===");
        System.out.println("ID: " + getId());
        System.out.println("Name: " + getName());
        System.out.println("Age: " + getAge());
        System.out.println("Medical Condition: " + medicalCondition);
        System.out.println("-----------------------");
    }
}
