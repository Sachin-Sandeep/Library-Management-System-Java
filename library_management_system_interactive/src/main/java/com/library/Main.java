// Main.java
package com.library;

import java.util.Scanner; // Import the Scanner class for user input

// Main class to demonstrate the functionality of the Library Management System
public class Main {
    public static void main(String[] args) {
        Library library = new Library();  // Create a new Library instance
        Scanner scanner = new Scanner(System.in); // Create a Scanner object to read user input

        // Add some initial books to the library for demonstration
        library.addBook("The Great Gatsby", "F. Scott Fitzgerald", "978-0743273565");
        library.addBook("1984", "George Orwell", "978-0451524935");
        library.addBook("To Kill a Mockingbird", "Harper Lee", "978-0061120084");
        library.addBook("The Lord of the Rings", "J.R.R. Tolkien", "978-0618053267");

        int choice; // Variable to store user's menu choice
        do {
            // Display the main menu options to the user
            System.out.println("\n--- Library Management System Menu ---");
            System.out.println("1. Add New Book");
            System.out.println("2. List All Books");
            System.out.println("3. Borrow a Book");
            System.out.println("4. Return a Book");
            System.out.println("5. Process Returned Book");
            System.out.println("6. List Currently Borrowed Books");
            System.out.println("0. Exit System");
            System.out.print("Enter your choice: ");

            // Read user's choice
            if (scanner.hasNextInt()) {
                choice = scanner.nextInt();
                scanner.nextLine(); // Consume newline left-over
            } else {
                System.out.println("Invalid input. Please enter a number.");
                scanner.nextLine(); // Consume invalid input
                choice = -1; // Set to invalid choice to trigger default case
                continue;
            }

            // Perform actions based on user's choice
            switch (choice) {
                case 1:
                    // Add New Book
                    System.out.print("Enter title: ");
                    String title = scanner.nextLine();
                    System.out.print("Enter author: ");
                    String author = scanner.nextLine();
                    System.out.print("Enter ISBN: ");
                    String isbn = scanner.nextLine();
                    library.addBook(title, author, isbn);
                    break;
                case 2:
                    // List All Books
                    library.listAllBooks();
                    break;
                case 3:
                    // Borrow a Book
                    System.out.print("Enter ISBN of book to borrow: ");
                    isbn = scanner.nextLine();
                    library.borrowBook(isbn);
                    break;
                case 4:
                    // Return a Book
                    System.out.print("Enter ISBN of book to return: ");
                    isbn = scanner.nextLine();
                    library.returnBook(isbn);
                    break;
                case 5:
                    // Process Returned Book
                    library.processReturnedBook();
                    break;
                case 6:
                    // List Currently Borrowed Books
                    library.listBorrowedBooks();
                    break;
                case 0:
                    // Exit System
                    System.out.println("Exiting Library Management System. Goodbye!");
                    break;
                default:
                    // Handle invalid choices
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 0); // Continue loop until user chooses to exit

        scanner.close(); // Close the scanner to release resources
    }
}
