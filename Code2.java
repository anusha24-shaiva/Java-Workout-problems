import java.util.Scanner;

// Rectangle class definition
class Rectangle {
    private double length;
    private double width;

    // Constructor to initialize length and width
    public Rectangle(double length, double width) {
        if (length <= 0 || width <= 0) {
            throw new IllegalArgumentException("Length and width must be positive numbers.");
        }
        this.length = length;
        this.width = width;
    }

    // Method to calculate area
    public double getArea() {
        return length * width;
    }

    // Method to calculate perimeter
    public double getPerimeter() {
        return 2 * (length + width);
    }

    // Getters
    public double getLength() {
        return length;
    }

    public double getWidth() {
        return width;
    }
}

public class Code2{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            // Input length and width
            System.out.print("Enter length of rectangle: ");
            double length = scanner.nextDouble();

            System.out.print("Enter width of rectangle: ");
            double width = scanner.nextDouble();

            // Create Rectangle object
            Rectangle rect = new Rectangle(length, width);

            // Display results
            System.out.println("\nRectangle Details:");
            System.out.println("Length: " + rect.getLength());
            System.out.println("Width: " + rect.getWidth());
            System.out.println("Area: " + rect.getArea());
            System.out.println("Perimeter: " + rect.getPerimeter());

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Invalid input. Please enter numeric values.");
        } finally {
            scanner.close();
        }
    }
}
