// CollegeDemo.java
public class CollegeDemo {

    // College class definition
    static class College {
        private String collegeName;
        private String location;

        // Constructor to initialize college details
        public College(String collegeName, String location) {
            if (collegeName == null || collegeName.trim().isEmpty() ||
                location == null || location.trim().isEmpty()) {
                throw new IllegalArgumentException("College name and location cannot be empty.");
            }
            this.collegeName = collegeName;
            this.location = location;
        }

        // Method to display college details
        public void displayDetails() {
            System.out.println("College Name: " + collegeName);
            System.out.println("Location: " + location);
            System.out.println("---------------------------");
        }
    }

    public static void main(String[] args) {
        try {
            // Creating 3 College objects
            College c1 = new College("National Institute of Technology", "Surathkal");
            College c2 = new College("Indian Institute of Science", "Bengaluru");
            College c3 = new College("Manipal Institute of Technology", "Manipal");

            // Displaying details of each college
            c1.displayDetails();
            c2.displayDetails();
            c3.displayDetails();

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
