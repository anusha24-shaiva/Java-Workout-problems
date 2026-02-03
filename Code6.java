import java.util.Scanner;

// Circle class definition
class Circle {
    private double radius; // Encapsulated radius

    // Constructor
    public Circle(double radius) {
        setRadius(radius); // Use setter for validation
    }

    // Setter with validation
    public void setRadius(double radius) {
        if (radius < 0) {
            throw new IllegalArgumentException("Radius cannot be negative.");
        }
        this.radius = radius;
    }

    // Getter
    public double getRadius() {
        return radius;
    }

    // Method to calculate area
    public double calculateArea() {
        return Math.PI * radius * radius;
    }
}

// Main class to test Circle
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter radius of the circle: ");
            double r = sc.nextDouble();

            Circle circle = new Circle(r); // Create Circle object
            double area = circle.calculateArea();

            System.out.printf("Area of the circle with radius %.2f is: %.2f%n",
                    circle.getRadius(), area);

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Invalid input. Please enter a numeric value.");
        } finally {
            sc.close();
        }
    }
}
