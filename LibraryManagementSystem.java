import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// 1. ENCAPSULATION: We hide the data (private) and provide access via methods.
class Book {
    private int id;
    private String title;
    private String author;
    private boolean isAvailable;

    public Book(int id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.isAvailable = true; // By default, a new book is available
    }

    // Getters
    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public boolean isAvailable() { return isAvailable; }

    // Setters
    public void setAvailable(boolean available) { isAvailable = available; }

    @Override
    public String toString() {
        String status = isAvailable ? "Available" : "Borrowed";
        return "ID: " + id + " | Title: " + title + " | Author: " + author + " | Status: " + status;
    }
}

// 2. DATA STRUCTURES: Using ArrayList to manage objects in memory.
class Library {
    private List<Book> books;

    public Library() {
        this.books = new ArrayList<>(); // Using dynamic array
    }

    public void addBook(Book book) {
        books.add(book);
        System.out.println("Success: '" + book.getTitle() + "' has been added to the library.");
    }

    public void viewAllBooks() {
        if (books.isEmpty()) {
            System.out.println("The library is currently empty.");
            return;
        }
        System.out.println("\n--- Library Catalog ---");
        for (Book book : books) {
            System.out.println(book.toString());
        }
    }

    public void borrowBook(int id) {
        for (Book book : books) {
            if (book.getId() == id) {
                if (book.isAvailable()) {
                    book.setAvailable(false);
                    System.out.println("Success: You have borrowed '" + book.getTitle() + "'.");
                } else {
                    System.out.println("Sorry: '" + book.getTitle() + "' is currently borrowed by someone else.");
                }
                return;
            }
        }
        System.out.println("Error: No book found with ID " + id);
    }

    public void returnBook(int id) {
        for (Book book : books) {
            if (book.getId() == id) {
                if (!book.isAvailable()) {
                    book.setAvailable(true);
                    System.out.println("Success: You have returned '" + book.getTitle() + "'.");
                } else {
                    System.out.println("Notice: This book was not borrowed.");
                }
                return;
            }
        }
        System.out.println("Error: No book found with ID " + id);
    }
}

// 3. MAIN CLASS: Handles the user interface loop.
public class LibraryManagementSystem {
    public static void main(String[] args) {
        Library library = new Library();
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        // Pre-load a book so the library isn't empty
        library.addBook(new Book(101, "Java: The Complete Reference", "Herbert Schildt"));

        System.out.println("Welcome to the Core Java Library System");

        while (running) {
            System.out.println("\n1. Add a Book");
            System.out.println("2. View All Books");
            System.out.println("3. Borrow a Book");
            System.out.println("4. Return a Book");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume the newline character

            switch (choice) {
                case 1:
                    System.out.print("Enter Book ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine(); // Consume newline
                    System.out.print("Enter Book Title: ");
                    String title = scanner.nextLine();
                    System.out.print("Enter Author: ");
                    String author = scanner.nextLine();
                    library.addBook(new Book(id, title, author));
                    break;
                case 2:
                    library.viewAllBooks();
                    break;
                case 3:
                    System.out.print("Enter Book ID to borrow: ");
                    int borrowId = scanner.nextInt();
                    library.borrowBook(borrowId);
                    break;
                case 4:
                    System.out.print("Enter Book ID to return: ");
                    int returnId = scanner.nextInt();
                    library.returnBook(returnId);
                    break;
                case 5:
                    running = false;
                    System.out.println("Exiting the system. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
        scanner.close();
    }
}