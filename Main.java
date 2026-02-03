// StudentDemo.java
import java.util.Scanner;

// Student class definition
class Student {
    String name;
    int age;
    double marks;

    // Constructor to initialize student details
    Student(String name, int age, double marks) {
        this.name = name;
        this.age = age;
        this.marks = marks;
    }

    // Method to display student details
    void display() {
        System.out.println("Name  : " + name);
        System.out.println("Age   : " + age);
        System.out.println("Marks : " + marks);
        System.out.println("----------------------");
    }
}

public class Main{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Create first student
        System.out.println("Enter details for Student 1:");
        System.out.print("Name: ");
        String name1 = sc.nextLine();
        System.out.print("Age: ");
        int age1 = sc.nextInt();
        System.out.print("Marks: ");
        double marks1 = sc.nextDouble();
        sc.nextLine(); // consume newline

        // Create second student
        System.out.println("\nEnter details for Student 2:");
        System.out.print("Name: ");
        String name2 = sc.nextLine();
        System.out.print("Age: ");
        int age2 = sc.nextInt();
        System.out.print("Marks: ");
        double marks2 = sc.nextDouble();

        // Create Student objects
        Student s1 = new Student(name1, age1, marks1);
        Student s2 = new Student(name2, age2, marks2);

        // Display student details
        System.out.println("\n--- Student Details ---");
        s1.display();
        s2.display();

        sc.close();
    }
}
