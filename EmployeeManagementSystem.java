// =============================================================
// Project: Employee Management System
// Language: Java
// Developer: [Your Name]
// Description: Console-based Employee Management System
//              using OOP concepts, Java Collections,
//              and Exception Handling (No File Handling).
// =============================================================

import java.util.*;

// =============================================================
// Employee Class - Represents an individual employee
// =============================================================
class Employee {
    private String name;
    private String role;
    private double salary;
    private double taxRate;
    private double niRate;

    // Constructor
    public Employee(String name, String role, double salary, double taxRate, double niRate) {
        this.name = name;
        this.role = role;
        this.salary = salary;
        this.taxRate = taxRate;
        this.niRate = niRate;
    }

    // Calculate Net Pay (after tax and NI deductions)
    public double calculateNetPay() {
        double tax = (salary * taxRate) / 100;
        double ni = (salary * niRate) / 100;
        return salary - (tax + ni);
    }

    // Calculate Annual Tax
    public double calculateAnnualTax() {
        return (salary * 12) * (taxRate / 100);
    }

    // Getter methods
    public String getName() {
        return name;
    }

    public String getRole() {
        return role;
    }

    public double getSalary() {
        return salary;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public double getNiRate() {
        return niRate;
    }

    // toString() method for clean output
    @Override
    public String toString() {
        return String.format(
            "Name: %-10s | Role: %-10s | Gross Pay: ₹%.2f | Net Pay: ₹%.2f",
            name, role, salary, calculateNetPay()
        );
    }
}

// =============================================================
// PayrollSystem Class - Manages all Employee operations
// =============================================================
public class EmployeeManagementSystem {

    private List<Employee> employees = new ArrayList<>();

    // Add a new employee
    public void addEmployee(Employee e) {
        employees.add(e);
        System.out.println("✅ Employee added successfully.\n");
    }

    // Delete employee by name
    public void deleteEmployee(String name) {
        boolean found = false;
        Iterator<Employee> iterator = employees.iterator();
        while (iterator.hasNext()) {
            Employee emp = iterator.next();
            if (emp.getName().equalsIgnoreCase(name)) {
                iterator.remove();
                System.out.println("🗑️ Employee '" + name + "' deleted successfully.\n");
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("⚠️ Employee not found.\n");
        }
    }

    // Display individual employee pay slip
    public void displayPaySlip(String name) {
        for (Employee e : employees) {
            if (e.getName().equalsIgnoreCase(name)) {
                System.out.println("\n============================");
                System.out.println("         PAY SLIP");
                System.out.println("============================");
                System.out.println(e.toString());
                System.out.println("============================\n");
                return;
            }
        }
        System.out.println("⚠️ Employee not found.\n");
    }

    // Display all employees
    public void displayAllEmployees() {
        if (employees.isEmpty()) {
            System.out.println("⚠️ No employees available.\n");
            return;
        }
        System.out.println("\n========= EMPLOYEE LIST =========");
        for (Employee e : employees) {
            System.out.println(e);
        }
        System.out.println("=================================\n");
    }

    // Main method (menu-driven)
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        EmployeeManagementSystem system = new EmployeeManagementSystem();

        while (true) {
            System.out.println("=== EMPLOYEE MANAGEMENT SYSTEM ===");
            System.out.println("1. Add Employee");
            System.out.println("2. Delete Employee");
            System.out.println("3. Display Pay Slip");
            System.out.println("4. Display All Employees");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            try {
                int choice = sc.nextInt();
                sc.nextLine(); // consume newline

                switch (choice) {
                    case 1:
                        System.out.print("Enter Employee Name: ");
                        String name = sc.nextLine();
                        System.out.print("Enter Role (Manager/Developer/Intern): ");
                        String role = sc.nextLine();
                        System.out.print("Enter Monthly Salary: ");
                        double salary = sc.nextDouble();
                        System.out.print("Enter Tax Rate (%): ");
                        double taxRate = sc.nextDouble();
                        System.out.print("Enter National Insurance Rate (%): ");
                        double niRate = sc.nextDouble();
                        system.addEmployee(new Employee(name, role, salary, taxRate, niRate));
                        break;

                    case 2:
                        System.out.print("Enter Employee Name to Delete: ");
                        String deleteName = sc.nextLine();
                        system.deleteEmployee(deleteName);
                        break;

                    case 3:
                        System.out.print("Enter Employee Name for Pay Slip: ");
                        String searchName = sc.nextLine();
                        system.displayPaySlip(searchName);
                        break;

                    case 4:
                        system.displayAllEmployees();
                        break;

                    case 5:
                        System.out.println("\n👋 Exiting Employee Management System. Goodbye!");
                        sc.close();
                        return;

                    default:
                        System.out.println("⚠️ Invalid choice! Please try again.\n");
                }
            } catch (InputMismatchException e) {
                System.out.println("⚠️ Invalid input! Please enter numeric values where required.\n");
                sc.nextLine(); // clear invalid input
            }
        }
    }
}
