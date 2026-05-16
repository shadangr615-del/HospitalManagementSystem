package hospitalsystem;

import java.io.*; 
import java.util.ArrayList;
import java.util.InputMismatchException; 
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ArrayList<Person> hospitalList = new ArrayList<>();
        ArrayList<Appointment> appointments = new ArrayList<>(); // إضافة مصفوفة المواعيد
        Scanner scanner = new Scanner(System.in);
        int choice = 0;

        do {
            // إضافة الـ try الكبيرة لحماية المنيو كامل
            try {
                System.out.println("\n=== Hospital Management System ===");
                System.out.println("1. Add New Doctor");
                System.out.println("2. Add New Patient");
                System.out.println("3. Create Appointment"); // ميزة جديدة
                System.out.println("4. Display All Records");
                System.out.println("5. Save Records to File"); // ميزة جديدة
                System.out.println("6. Exit");
                System.out.print("Enter your choice: ");
                choice = scanner.nextInt();
                scanner.nextLine(); 

                switch (choice) {
                    case 1:
                        System.out.print("Enter Doctor ID: ");
                        int docId = scanner.nextInt(); scanner.nextLine();
                        System.out.print("Enter Doctor Name: ");
                        String docName = scanner.nextLine();
                        System.out.print("Enter Doctor Age: ");
                        int docAge = scanner.nextInt(); scanner.nextLine();
                        System.out.print("Enter Specialty: ");
                        String specialty = scanner.nextLine();
                        hospitalList.add(new Doctor(docId, docName, docAge, specialty));
                        System.out.println("Doctor added successfully!");
                        break;

                    case 2:
                        System.out.print("Enter Patient ID: ");
                        int patId = scanner.nextInt(); scanner.nextLine();
                        System.out.print("Enter Patient Name: ");
                        String patName = scanner.nextLine();
                        System.out.print("Enter Patient Age: ");
                        int patAge = scanner.nextInt(); scanner.nextLine();
                        System.out.print("Enter Medical Condition: ");
                        String condition = scanner.nextLine();
                        hospitalList.add(new Patient(patId, patName, patAge, condition));
                        System.out.println("Patient added successfully!");
                        break;

                    case 3: // برمجة كلاس الـ Appointment
                        if (hospitalList.size() < 2) {
                            System.out.println("Error: Add at least one doctor and one patient first!");
                            break;
                        }
                        System.out.print("Enter Appointment Date (YYYY-MM-DD): ");
                        String date = scanner.nextLine();
                        
                        Doctor doc = null; Patient pat = null;
                        for (Person p : hospitalList) {
                            if (p instanceof Doctor && doc == null) doc = (Doctor) p;
                            if (p instanceof Patient && pat == null) pat = (Patient) p;
                        }
                        if (doc != null && pat != null) {
                            appointments.add(new Appointment(doc, pat, date));
                            System.out.println("Appointment created successfully!");
                        }
                        break;

                    case 4:
                        System.out.println("\n--- Hospital Members ---");
                        for (Person p : hospitalList) p.displayInfo();
                        System.out.println("\n--- Appointments ---");
                        for (Appointment app : appointments) app.displayInfo();
                        break;

                    case 5: // برمجة الـ File I/O مع الـ try-catch الخاصة به
                        try (PrintWriter writer = new PrintWriter(new FileWriter("hospital_data.txt"))) {
                            writer.println("=== Hospital Data ===");
                            for (Person p : hospitalList) {
                                if (p instanceof Doctor) writer.println("Doctor: " + p.getName());
                                if (p instanceof Patient) writer.println("Patient: " + p.getName());
                            }
                            System.out.println("Saved successfully to 'hospital_data.txt'!");
                        } catch (IOException e) {
                            System.out.println("File Error: Could not save.");
                        }
                        break;

                    case 6:
                        System.out.println("Exiting...");
                        break;
                }

            } catch (InputMismatchException e) {
                // الـ Catch حقت حماية البرنامج من المدخلات الخاطئة
                System.out.println("Error: Please enter numbers only!");
                scanner.nextLine(); 
                choice = 0; 
            }
        } while (choice != 6);
        scanner.close();
    }
}
