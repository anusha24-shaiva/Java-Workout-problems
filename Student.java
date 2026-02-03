public class Student {
    // Private variables, encapsulated within the class
    private String name;
    private int marks;

    // Constructor to initialize name and marks
    public Student(String name, int marks) {
        this.name = name;
        setMarks(marks); // Use setter to enforce validation
    }

    // Getter for name (optional if needed)
    public String getName() {
        return name;
    }

    // Setter for name (optional if you want to allow changes)
    public void setName(String name) {
        this.name = name;
    }

    // Getter for marks ensuring encapsulation
    public int getMarks() {
        return marks;
    }

    // Setter for marks with validation to protect against invalid values
    public void setMarks(int marks) {
        if (marks >= 0 && marks <= 100) {  // Example protection: marks within 0-100
            this.marks = marks;
        } else {
            System.out.println("Invalid marks. Must be between 0 and 100.");
        }
    }

    // Method to add marks safely (e.g., for incrementing)
    public void addMarks(int additionalMarks) {
        if (marks + additionalMarks <= 100) {
            this.marks += additionalMarks;
        } else {
            System.out.println("Cannot exceed 100 marks.");
        }
    }

    // Method to display student information
    public void displayStudent() {
        System.out.println("Name: " + name);
        System.out.println("Marks: " + marks);
    }

    // Main method for testing the Student class
    public static void main(String[] args) {
        Student student = new Student("Alice", 85);
        student.displayStudent();

        // Attempt to set invalid marks
        student.setMarks(110);  // Should show warning
        student.displayStudent();

        // Safely increment marks
        student.addMarks(10);
        student.displayStudent();
    }
}