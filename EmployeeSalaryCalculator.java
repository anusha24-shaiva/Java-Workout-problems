import java.util.Scanner;

// Employee class definition
class Employee {
    private String name;
    private double basicSalary;

    // Constructor
    public Employee(String name, double basicSalary) {
        if (basicSalary < 0) {
            throw new IllegalArgumentException("Basic salary cannot be negative.");
        }
        this.name = name;
        this.basicSalary = basicSalary;
    }

    // Method to calculate gross salary
    public double calculateGrossSalary() {
        double hra = 0.20 * basicSalary; // 20% HRA
        double da = 0.10 * basicSalary;  // 10% DA
        return basicSalary + hra + da;
    }

    // Method to display employee details
    public void displayDetails() {
        System.out.println("\nEmployee Details:");
        System.out.println("Name: " + name);
        System.out.printf("Basic Salary: %.2f\n", basicSalary);
        System.out.printf("Gross Salary: %.2f\n", calculateGrossSalary());
    }
}

public class EmployeeSalaryCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            // Input employee name
            System.out.print("Enter employee name: ");
            String name = sc.nextLine().trim();

            // Input basic salary
            System.out.print("Enter basic salary: ");
            if (!sc.hasNextDouble()) {
                System.out.println("Invalid salary input. Please enter a numeric value.");
                return;
            }
            double basicSalary = sc.nextDouble();

            // Create Employee object
            Employee emp = new Employee(name, basicSalary);

            // Display details
            emp.displayDetails();

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}

