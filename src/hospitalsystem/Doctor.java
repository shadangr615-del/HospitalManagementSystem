package hospitalsystem; // تأكدي أن اسم الـ package يطابق حزمتكم

// extends تعني أن كلاس Doctor يرث من كلاس Person
public class Doctor extends Person {
    
    // Encapsulation: المتغير private
    private String specialty;

    // Constructor (دالة البناء)
    public Doctor(int id, String name, int age, String specialty) {
        // super تستدعي دالة البناء في كلاس الأب (Person) لتخزين البيانات الأساسية
        super(id, name, age);
        this.specialty = specialty;
    }

    // Getter and Setter للتخصص
    public String getSpecialty() {
        return specialty;
    }

    public void setSpecialty(String specialty) {
        this.specialty = specialty;
    }

    // هنا برمجنا الميثود حقت العرض (Method Overriding) الخاصة بالطبيب
    @Override
    public void displayInfo() {
        System.out.println("=== Doctor Details ===");
        System.out.println("ID: " + getId());
        System.out.println("Name: " + getName());
        System.out.println("Age: " + getAge());
        System.out.println("Specialty: " + specialty);
        System.out.println("----------------------");
    }
}
