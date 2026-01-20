import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class CollegeManagementSystem {

    // === Inner class: Student ===
    static class Student {
        private int id;
        private String name;
        private String department;

        public Student(int id, String name, String department) {
            this.id = id;
            this.name = name;
            this.department = department;
        }

        public String toString() {
            return "ID: " + id + ", Name: " + name + ", Department: " + department;
        }
    }

    // === Inner class: StudentManager ===
    static class StudentManager {
        private List<Student> students = new ArrayList<>();

        public void addStudent(int id, String name, String department) {
            Student s = new Student(id, name, department);
            students.add(s);
            System.out.println("Student added successfully!\n");
        }

        public void viewStudents() {
            if (students.isEmpty()) {
                System.out.println("No students found.\n");
                return;
            }

            System.out.println("List of Students:");
            for (Student s : students) {
                System.out.println(s);
            }
            System.out.println();
        }
    }

    // === Main method ===
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentManager manager = new StudentManager();

        while (true) {
            System.out.println("=== College Management System ===");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Exit");
            System.out.print("Choose an option: ");

            int choice = sc.nextInt();
            sc.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine(); // consume newline

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Department: ");
                    String dept = sc.nextLine();

                    manager.addStudent(id, name, dept);
                    break;

                case 2:
                    manager.viewStudents();
                    break;

                case 3:
                    System.out.println("Exiting system. Goodbye!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice. Try again.\n");
            }
        }
    }
}
