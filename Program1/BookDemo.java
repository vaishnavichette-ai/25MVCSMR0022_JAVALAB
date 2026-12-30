package LAB.Program1;
class Book {
    // Fields (Instance Variables)
    String title;
    String author;
    double price;

    // 1. Default Constructor (No arguments)
    public Book() {
        this.title = "Unknown Title";
        this.author = "Unknown Author";
        this.price = 0.0;
    }

    // 2. Overloaded Constructor (2 parameters: title and author)
    public Book(String title, String author) {
        this.title = title;
        this.author = author;
        this.price = 199.0; // Default base price
    }

    // 3. Parameterized Constructor (All 3 parameters)
    public Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }

    // Method to display book details
    public void displayDetails() {
        System.out.println("Title  : " + title);
        System.out.println("Author : " + author);
        System.out.println("Price  : ₹" + price);
        System.out.println("-----------------------------");
    }
}

// Driver Class

public class BookDemo {
    public static void main(String[] args) {
        // Creating object using Default Constructor
        System.out.println("1. Using Default Constructor:");
        Book book1 = new Book();
        book1.displayDetails();

        // Creating object using Overloaded Constructor (2 arguments)
        System.out.println("2. Using Overloaded Constructor (Title & Author):");
        Book book2 = new Book("Clean Code", "Robert C. Martin");
        book2.displayDetails();

        // Creating object using Fully Parameterized Constructor (3 arguments)
        System.out.println("3. Using Fully Parameterized Constructor:");
        Book book3 = new Book("Effective Java", "Joshua Bloch", 650.50);
        book3.displayDetails();
    }
}
