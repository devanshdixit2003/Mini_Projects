package Mini_Pro3;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;

// Custom Exception for student validation
class StudentException extends Exception {
    public StudentException(String message) {
        super(message);
    }
}

// Student class
class Student {
    String eno;
    String name;
    String sem;
    String branch;
    double percentage;

    public Student(String eno, String name, String sem, String branch, double percentage) {
        this.eno = eno;
        this.name = name;
        this.sem = sem;
        this.branch = branch;
        this.percentage = percentage;
    }

    @Override
    public String toString() {
        return "Eno: " + eno + ", Name: " + name + ", Sem: " + sem + ", Branch: " + branch + ", Percentage: " + percentage;
    }
}

public class StudentManagement {
    static ArrayList<Student> students = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    // Hardcoded login credentials
    static String USERNAME = "admin";
    static String PASSWORD = "password123";

    public static void main(String[] args) {
        if (!login()) return;

        while (true) {
            System.out.println("\n1. Add Students\n2. Display All Students\n3. Search Students by Eno\n4. Update Students Branch\n5. Delete Students by Eno\n6. Display Sorted Students\n7. Exit");
            System.out.print("Enter your choice: ");
            String choice = sc.nextLine();

            switch (choice) {
                case "1": addStudent(); break;
                case "2": displayStudents(); break;
                case "3": searchStudent(); break;
                case "4": updateBranch(); break;
                case "5": deleteStudent(); break;
                case "6": displaySortedStudents(); break;
                case "7": System.out.println("Exiting program."); return;
                default: System.out.println("Invalid choice! Try again.");
            }
        }
    }

    static boolean login() {
        System.out.println("==== LOGIN ====");
        System.out.print("Enter username: ");
        String username = sc.nextLine();
        System.out.print("Enter password: ");
        String password = sc.nextLine();
        if (username.equals(USERNAME) && password.equals(PASSWORD)) {
            System.out.println("Login successful!");
            return true;
        } else {
            System.out.println("Invalid username or password.");
            return false;
        }
    }

    static void addStudent() {
        try {
            System.out.print("Enter student Eno: ");
            String eno = sc.nextLine();
            for (Student s : students) {
                if (s.eno.equals(eno)) throw new StudentException("Student Eno must be unique.");
            }

            System.out.print("Enter student name: ");
            String name = sc.nextLine();

            System.out.print("Enter semester: ");
            String sem = sc.nextLine();
            if (sem.isEmpty()) throw new StudentException("Semester cannot be empty.");

            System.out.print("Enter branch: ");
            String branch = sc.nextLine();
            if (branch.isEmpty()) throw new StudentException("Branch cannot be empty.");

            System.out.print("Enter percentage: ");
            double percentage = Double.parseDouble(sc.nextLine());
            if (percentage < 0) throw new StudentException("Percentage must be positive.");

            students.add(new Student(eno, name, sem, branch, percentage));
            System.out.println("Student added successfully!");

        } catch (StudentException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Invalid input! Percentage must be a number.");
        }
    }

    static void displayStudents() {
        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }
        System.out.println("==== All Students ====");
        for (Student s : students) {
            System.out.println(s);
        }
    }

    static void searchStudent() {
        System.out.print("Enter Eno to search: ");
        String eno = sc.nextLine();
        for (Student s : students) {
            if (s.eno.equals(eno)) {
                System.out.println("Student found:");
                System.out.println(s);
                return;
            }
        }
        System.out.println("Student not found.");
    }

    static void updateBranch() {
        System.out.print("Enter Eno to update branch: ");
        String eno = sc.nextLine();
        for (Student s : students) {
            if (s.eno.equals(eno)) {
                System.out.print("Enter new branch: ");
                String branch = sc.nextLine();
                if (branch.isEmpty()) {
                    System.out.println("Branch cannot be empty.");
                    return;
                }
                s.branch = branch;
                System.out.println("Branch updated successfully!");
                return;
            }
        }
        System.out.println("Student not found.");
    }

    static void deleteStudent() {
        System.out.print("Enter Eno to delete: ");
        String eno = sc.nextLine();
        for (Student s : students) {
            if (s.eno.equals(eno)) {
                students.remove(s);
                System.out.println("Student deleted successfully!");
                return;
            }
        }
        System.out.println("Student not found.");
    }

    static void displaySortedStudents() {
        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }
        ArrayList<Student> sortedList = new ArrayList<>(students);
        sortedList.sort(Comparator.comparing(s -> s.name));
        System.out.println("==== Students Sorted by Name ====");
        for (Student s : sortedList) {
            System.out.println(s);
        }
    }
}

