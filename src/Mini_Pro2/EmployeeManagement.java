package Mini_Pro2;

import java.io.*;
import java.util.*;

public class EmployeeManagement {
    private static Map<Integer, Employee> employees = new HashMap<>();
    private static final String FILE_NAME = "employees.dat";
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        // Load employees from file
        loadFromFile();

        // Simple login
        if (!login()) {
            System.out.println("Invalid credentials! Exiting...");
            return;
        }

        int choice;
        do {
            showMenu();
            choice = Integer.parseInt(sc.nextLine());
            switch (choice) {
                case 1 -> addEmployee();
                case 2 -> displayAll();
                case 3 -> searchById();
                case 4 -> updateSalary();
                case 5 -> deleteEmployee();
                case 6 -> displaySorted();
                case 7 -> displayDepartments();
                case 8 -> System.out.println("Exiting...");
                default -> System.out.println("Invalid choice! Try again.");
            }
        } while (choice != 8);
    }

    // ===================== LOGIN =====================
    private static boolean login() {
        System.out.print("Enter username: ");
        String user = sc.nextLine();
        System.out.print("Enter password: ");
        String pass = sc.nextLine();
        return user.equals("admin") && pass.equals("admin123");
    }

    // ===================== MENU =====================
    private static void showMenu() {
        System.out.println("\n==== Employee Management ====");
        System.out.println("1. Add Employee");
        System.out.println("2. Display All Employees");
        System.out.println("3. Search Employee by ID");
        System.out.println("4. Update Employee Salary");
        System.out.println("5. Delete Employee");
        System.out.println("6. Display Sorted Employees");
        System.out.println("7. Display Departments");
        System.out.println("8. Exit");
        System.out.print("Enter choice: ");
    }

    // ===================== ADD EMPLOYEE =====================
    private static void addEmployee() {
        try {
            System.out.print("Enter ID: ");
            int id = Integer.parseInt(sc.nextLine());
            if (employees.containsKey(id)) {
                System.out.println("Error: Employee ID must be unique!");
                return;
            }

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Department: ");
            String dept = sc.nextLine();
            if (dept.isEmpty()) {
                System.out.println("Error: Department cannot be empty!");
                return;
            }

            System.out.print("Enter Salary: ");
            double salary = Double.parseDouble(sc.nextLine());
            if (salary <= 0) {
                System.out.println("Error: Salary must be positive!");
                return;
            }

            Employee emp = new Employee(id, name, dept, salary);
            employees.put(id, emp);
            saveToFile();
            System.out.println("Employee added successfully!");
        } catch (NumberFormatException e) {
            System.out.println("Invalid input! " + e.getMessage());
        }
    }

    // ===================== DISPLAY ALL =====================
    private static void displayAll() {
        if (employees.isEmpty()) {
            System.out.println("No employees found!");
            return;
        }
        System.out.println("---- All Employees ----");
        employees.values().forEach(System.out::println);
    }

    // ===================== SEARCH BY ID =====================
    private static void searchById() {
        System.out.print("Enter Employee ID to search: ");
        try {
            int id = Integer.parseInt(sc.nextLine());
            Employee emp = employees.get(id);
            if (emp != null) System.out.println(emp);
            else System.out.println("Employee not found!");
        } catch (NumberFormatException e) {
            System.out.println("Invalid input!");
        }
    }

    // ===================== UPDATE SALARY =====================
    private static void updateSalary() {
        System.out.print("Enter Employee ID: ");
        try {
            int id = Integer.parseInt(sc.nextLine());
            Employee emp = employees.get(id);
            if (emp == null) {
                System.out.println("Employee not found!");
                return;
            }
            System.out.print("Enter new Salary: ");
            double salary = Double.parseDouble(sc.nextLine());
            if (salary <= 0) {
                System.out.println("Salary must be positive!");
                return;
            }
            emp.setSalary(salary);
            saveToFile();
            System.out.println("Salary updated successfully!");
        } catch (NumberFormatException e) {
            System.out.println("Invalid input!");
        }
    }

    // ===================== DELETE EMPLOYEE =====================
    private static void deleteEmployee() {
        System.out.print("Enter Employee ID to delete: ");
        try {
            int id = Integer.parseInt(sc.nextLine());
            if (employees.remove(id) != null) {
                saveToFile();
                System.out.println("Employee deleted successfully!");
            } else {
                System.out.println("Employee not found!");
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid input!");
        }
    }

    // ===================== DISPLAY SORTED =====================
    private static void displaySorted() {
        System.out.println("---- Sorted Employees by Name ----");
        employees.values().stream()
                .sorted(Comparator.comparing(Employee::getName))
                .forEach(System.out::println);
    }

    // ===================== DISPLAY DEPARTMENTS =====================
    private static void displayDepartments() {
        System.out.println("---- Departments ----");
        Set<String> depts = new HashSet<>();
        employees.values().forEach(e -> depts.add(e.getDepartment()));
        depts.forEach(System.out::println);
    }

    // ===================== FILE HANDLING =====================
    private static void saveToFile() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(employees);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @SuppressWarnings("unchecked")
    private static void loadFromFile() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return;
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            employees = (Map<Integer, Employee>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}

