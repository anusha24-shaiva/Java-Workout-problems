public class Employee {
    // Private field for salary
    private double salary;

    // Setter method with validation
    public void setSalary(double salary) {
        if (salary < 0) {
            System.out.println("Error: Salary cannot be negative.");
        } else {
            this.salary = salary;
        }
    }

    // Getter method
    public double getSalary() {
        return salary;
    }

    // Optional: Constructor
    public Employee(double salary) {
        setSalary(salary); // Use setter to apply validation
    }

    // Main method for testing
    public static void main(String[] args) {
        Employee emp = new Employee(5000);
        System.out.println("Initial Salary: " + emp.getSalary());

        emp.setSalary(-2000); // Invalid case
        System.out.println("After invalid update: " + emp.getSalary());

        emp.setSalary(8000); // Valid case
        System.out.println("After valid update: " + emp.getSalary());
    }
}
