// BookDemo.java
import java.util.ArrayList;
import java.util.List;

// Book class definition
class Book {
    private String title;
    private String author;
    private double price;

    // Constructor
    public Book(String title, String author, double price) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Title cannot be empty.");
        }
        if (author == null || author.trim().isEmpty()) {
            throw new IllegalArgumentException("Author cannot be empty.");
        }
        if (price < 0) {
            throw new IllegalArgumentException("Price cannot be negative.");
        }
        this.title = title;
        this.author = author;
        this.price = price;
    }

    // Method to display book details
    public void displayDetails() {
        System.out.printf("Title: %s | Author: %s | Price: ₹%.2f%n", title, author, price);
    }
}

public class BookDemo {
    public static void main(String[] args) {
        try {
            // Create 3 book objects
            Book book1 = new Book("The Alchemist", "Paulo Coelho", 499.50);
            Book book2 = new Book("Clean Code", "Robert C. Martin", 799.00);
            Book book3 = new Book("Java: The Complete Reference", "Herbert Schildt", 1250.75);

            // Store books in a list
            List<Book> books = new ArrayList<>();
            books.add(book1);
            books.add(book2);
            books.add(book3);

            // Display all book details
            System.out.println("Book Details:");
            for (Book b : books) {
                b.displayDetails();
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Error creating book: " + e.getMessage());
        }
    }
}

