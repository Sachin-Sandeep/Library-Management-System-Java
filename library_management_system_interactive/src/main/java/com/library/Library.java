// Library.java
package com.library;

import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.Collections;

// Library class to manage books and users
public class Library {
    // Using a Linked List to store books for efficient insertion/deletion
    private LinkedList<Book> books;  // Stores Book objects
    // Using a Stack for borrowed books (LIFO for last borrowed first returned idea)
    private Stack<String> borrowedStack; // Stores ISBNs of borrowed books
    // Using a Queue for books waiting to be processed/returned (FIFO)
    private Queue<String> returnQueue; // Stores ISBNs of books to be returned
    // Using a HashMap for quick lookup of books by ISBN
    private Map<String, Book> bookLookup; // Key: ISBN, Value: Book object

    public Library() {
        this.books = new LinkedList<>();
        this.borrowedStack = new Stack<>();
        this.returnQueue = new Queue<>();
        this.bookLookup = new HashMap<>();
    }

    // Add a new book to the library
    public boolean addBook(String title, String author, String isbn) {
        if (bookLookup.containsKey(isbn)) {
            System.out.println("Error: Book with ISBN " + isbn + " already exists.");
            return false;
        }
        Book newBook = new Book(title, author, isbn);
        books.append(newBook);  // Add to linked list
        bookLookup.put(isbn, newBook); // Add to lookup map
        System.out.println("Book \'" + title + "\' added to the library.");
        return true;
    }

    // Remove a book from the library by ISBN
    public boolean removeBook(String isbn) {
        Book bookToRemove = bookLookup.get(isbn);
        if (bookToRemove == null) {
            System.out.println("Error: Book with ISBN " + isbn + " not found.");
            return false;
        }
        if (bookToRemove.isBorrowed()) {
            System.out.println("Error: Book \'" + bookToRemove.getTitle() + "\' is currently borrowed and cannot be removed.");
            return false;
        }

        // Remove from linked list
        if (books.remove(bookToRemove)) {
            bookLookup.remove(isbn); // Remove from lookup map
            System.out.println("Book \'" + bookToRemove.getTitle() + "\' removed from the library.");
            return true;
        }
        return false;
    }

    // Borrow a book by ISBN
    public boolean borrowBook(String isbn) {
        Book book = bookLookup.get(isbn);
        if (book == null) {
            System.out.println("Error: Book with ISBN " + isbn + " not found.");
            return false;
        }
        if (book.isBorrowed()) {
            System.out.println("Error: Book \'" + book.getTitle() + "\' is already borrowed.");
            return false;
        }

        book.setBorrowed(true);
        borrowedStack.push(isbn); // Add to borrowed stack
        System.out.println("Book \'" + book.getTitle() + "\' borrowed successfully.");
        return true;
    }

    // Return a book by ISBN
    public boolean returnBook(String isbn) {
        Book book = bookLookup.get(isbn);
        if (book == null) {
            System.out.println("Error: Book with ISBN " + isbn + " not found.");
            return false;
        }
        if (!book.isBorrowed()) {
            System.out.println("Error: Book \'" + book.getTitle() + "\' was not borrowed.");
            return false;
        }

        // Simulate returning by adding to a queue for processing
        returnQueue.enqueue(isbn);
        System.out.println("Book \'" + book.getTitle() + "\' added to return queue.");
        return true;
    }

    // Process a book from the return queue
    public Book processReturnedBook() {
        if (returnQueue.isEmpty()) {
            System.out.println("No books in the return queue.");
            return null;
        }

        String isbn = returnQueue.dequeue();
        Book book = bookLookup.get(isbn);
        if (book != null) {
            book.setBorrowed(false);
            // For a real system, you'd need to search and remove from stack or use a different structure
            System.out.println("Book \'" + book.getTitle() + "\' processed and returned to library.");
            return book;
        }
        return null;
    }

    // Display all books in the library
    public void listAllBooks() {
        System.out.println("\n--- All Books in Library ---");
        if (books.isEmpty()) {
            System.out.println("The library is empty.");
            return;
        }
        for (Book book : books.toList()) {
            System.out.println(book);
        }
        System.out.println("--------------------------");
    }

    // Display currently borrowed books (from stack)
    public void listBorrowedBooks() {
        System.out.println("\n--- Currently Borrowed Books (Last Borrowed First) ---");
        if (borrowedStack.isEmpty()) {
            System.out.println("No books are currently borrowed.");
            return;
        }
        // Iterate through stack items in LIFO order
        List<String> borrowedIsbns = borrowedStack.getItems();
        Collections.reverse(borrowedIsbns); // Reverse to show LIFO order
        for (String isbn : borrowedIsbns) {
            Book book = bookLookup.get(isbn);
            if (book != null) {
                System.out.println(book);
            }
        }
        System.out.println("-----------------------------------------------------");
    }

    // Display books in the return queue (First In First Out)
    public void listReturnQueue() {
        System.out.println("\n--- Books in Return Queue (First In First Out) ---");
        if (returnQueue.isEmpty()) {
            System.out.println("No books in the return queue.");
            return;
        }
        for (String isbn : returnQueue.getItems()) {
            Book book = bookLookup.get(isbn);
            if (book != null) {
                System.out.println(book);
            }
        }
        System.out.println("--------------------------------------------------");
    }
}
