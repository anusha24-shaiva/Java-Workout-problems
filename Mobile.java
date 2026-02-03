public class Mobile {
    private String brand;
    private int batteryPercentage;

    // Constructor
    public Mobile(String brand, int batteryPercentage) {
        this.brand = brand;
        setBatteryPercentage(batteryPercentage); // Use setter for validation
    }

    // Getter for brand
    public String getBrand() {
        return brand;
    }

    // Setter for brand
    public void setBrand(String brand) {
        if (brand != null && !brand.trim().isEmpty()) {
            this.brand = brand;
        } else {
            throw new IllegalArgumentException("Brand cannot be null or empty.");
        }
    }

    // Getter for batteryPercentage
    public int getBatteryPercentage() {
        return batteryPercentage;
    }

    // Setter with validation
    private void setBatteryPercentage(int batteryPercentage) {
        if (batteryPercentage < 0) {
            this.batteryPercentage = 0;
        } else if (batteryPercentage > 100) {
            this.batteryPercentage = 100;
        } else {
            this.batteryPercentage = batteryPercentage;
        }
    }

    // Method to charge the battery
    public void charge(int percent) {
        if (percent < 0) {
            throw new IllegalArgumentException("Charge percent cannot be negative.");
        }
        setBatteryPercentage(this.batteryPercentage + percent);
    }

    // Method to use battery
    public void useBattery(int percent) {
        if (percent < 0) {
            throw new IllegalArgumentException("Usage percent cannot be negative.");
        }
        setBatteryPercentage(this.batteryPercentage - percent);
    }

    // Display mobile details
    public void displayStatus() {
        System.out.println("Brand: " + brand + ", Battery: " + batteryPercentage + "%");
    }

    // Main method for testing
    public static void main(String[] args) {
        try {
            Mobile m1 = new Mobile("Samsung", 50);
            m1.displayStatus();

            m1.charge(30); // Should go to 80%
            m1.displayStatus();

            m1.charge(50); // Should cap at 100%
            m1.displayStatus();

            m1.useBattery(20); // Should go to 80%
            m1.displayStatus();

            m1.useBattery(200); // Should cap at 0%
            m1.displayStatus();
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

