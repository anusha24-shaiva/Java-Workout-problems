// Car.java
public class Car {
    private String brand;
    private String model;
    private double price;

    // Constructor to initialize Car object
    public Car(String brand, String model, double price) {
        if (brand == null || brand.isEmpty()) {
            throw new IllegalArgumentException("Brand cannot be null or empty.");
        }
        if (model == null || model.isEmpty()) {
            throw new IllegalArgumentException("Model cannot be null or empty.");
        }
        if (price < 0) {
            throw new IllegalArgumentException("Price cannot be negative.");
        }
        this.brand = brand;
        this.model = model;
        this.price = price;
    }

    // Method to display car details
    public void displayDetails() {
        System.out.println("Car Details:");
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.printf("Price: ₹%.2f%n", price);
    }

 
    public static void main(String[] args) {
        try {
            // Create Car object
            Car car1 = new Car("Toyota", "Camry", 3000000);
            car1.displayDetails();

            System.out.println();

            Car car2 = new Car("Tesla", "Model 3", 4500000);
            car2.displayDetails();

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

