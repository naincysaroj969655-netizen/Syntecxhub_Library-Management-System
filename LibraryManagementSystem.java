import java.util.ArrayList;
import java.util.Scanner;

// Book class to store details of each book
class Book {
    int id;
    String title;
    String author;

    // Constructor
    Book(int id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
    }

    // Method to display book info
    public void displayBook() {
        System.out.println("Book ID: " + id + ", Title: " + title + ", Author: " + author);
    }
}

// Main class
public class LibraryManagementSystem {

    static ArrayList<Book> library = new ArrayList<>(); // Store all books
    static Scanner sc = new Scanner(System.in);

    // Add book method
    public static void addBook() {
        System.out.print("Enter Book ID: ");
        int id = sc.nextInt();
        sc.nextLine(); // consume newline

        System.out.print("Enter Book Title: ");
        String title = sc.nextLine();

        System.out.print("Enter Book Author: ");
        String author = sc.nextLine();

        library.add(new Book(id, title, author));
        System.out.println("✅ Book added successfully!");
    }

    // Remove book method
    public static void removeBook() {
        System.out.print("Enter Book ID to remove: ");
        int id = sc.nextInt();
        boolean found = false;

        for (Book b : library) {
            if (b.id == id) {
                library.remove(b);
                System.out.println("🗑️ Book removed successfully!");
                found = true;
                break;
            }
        }
        if (!found)
            System.out.println("❌ Book not found!");
    }

    // Search book method
    public static void searchBook() {
        sc.nextLine();
        System.out.print("Enter Book Title to search: ");
        String title = sc.nextLine();
        boolean found = false;

        for (Book b : library) {
            if (b.title.equalsIgnoreCase(title)) {
                System.out.println("✅ Book Found:");
                b.displayBook();
                found = true;
                break;
            }
        }
        if (!found)
            System.out.println("❌ Book not found!");
    }

    // Display all books
    public static void displayAllBooks() {
        if (library.isEmpty()) {
            System.out.println("📂 No books available in the library.");
        } else {
            System.out.println("\n📚 All Books in Library:");
            for (Book b : library) {
                b.displayBook();
            }
        }
    }

    // Main method
    public static void main(String[] args) {
        int choice;

        do {
            System.out.println("\n===== LIBRARY MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Book");
            System.out.println("2. Remove Book");
            System.out.println("3. Search Book");
            System.out.println("4. Display All Books");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1 -> addBook();
                case 2 -> removeBook();
                case 3 -> searchBook();
                case 4 -> displayAllBooks();
                case 5 -> System.out.println("👋 Exiting Program...");
                default -> System.out.println("❌ Invalid choice! Try again.");
            }
        } while (choice != 5);
    }
}