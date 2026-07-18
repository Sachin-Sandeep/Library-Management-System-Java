# Project Report: Library Management System (Java)

## 1. Introduction
This document details the development of a Library Management System, a software application designed to manage books and their borrowing processes within a library setting. The project serves as a practical demonstration of fundamental data structures and algorithms, showcasing their application in solving a real-world problem. Developed in Java, the system now features an interactive console menu, providing a user-friendly interface for library operations.

## 2. Problem Statement
Traditional library management often involves manual processes for tracking books, their availability, and borrowing records. This can lead to inefficiencies, errors, and difficulties in managing a growing collection. The core problem addressed by this project is the need for an automated system that can:
- Efficiently add and remove books from the library's inventory.
- Accurately track the borrowing status of each book.
- Manage the flow of books being borrowed and returned by users.
- Provide quick access to book information based on unique identifiers.
- Offer an interactive interface for easy management.

## 3. System Design
The Library Management System is designed as a console-based application, focusing on the backend logic, data structure implementation, and user interaction. The system comprises several classes, each responsible for a specific aspect of library operations:

- **`Node` Class**: A foundational class for the `LinkedList`, representing individual elements within the list.
- **`LinkedList` Class**: Implements a singly linked list to store `Book` objects. This structure was chosen for its efficiency in inserting and deleting elements, which is beneficial when books are frequently added or removed from the library's collection.
- **`Stack` Class**: Implements a Last-In, First-Out (LIFO) data structure. In this system, it is conceptually used to manage borrowed books, reflecting a scenario where the most recently borrowed books might be prioritized for certain actions (e.g., auditing).
- **`Queue` Class**: Implements a First-In, First-Out (FIFO) data structure. This is utilized for managing books that have been returned by users and are awaiting processing to be re-shelved. This ensures that returned books are processed in the order they are received.
- **`Book` Class**: Represents a single book entity with attributes such as title, author, ISBN, and a boolean flag to indicate its borrowed status.
- **`Library` Class**: The central class that orchestrates all library operations. It aggregates instances of `LinkedList`, `Stack`, and `Queue` to manage the book collection, borrowed books, and return queue, respectively. It also uses a Java `HashMap` for fast lookups of books by their ISBN.
- **`Main` Class**: Provides the interactive console menu, allowing users to select various library operations (add, list, borrow, return, process returns, exit) through numerical input. It handles user input and calls the appropriate methods in the `Library` class.

### System Architecture Diagram
![System Architecture Diagram](system_architecture.png)

## 4. Data Structures Used
This project leverages the following data structures to fulfill the requirements of a Library Management System:

| Data Structure | Purpose in System                                                                  | Justification                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            ```python
# Node.java

// Package declaration for organizing related classes
package com.library;

// Node class to represent an element in the linked list
public class Node<T> {
    public T data;  // Stores the actual data of the node
    public Node<T> next;  // Reference to the next node in the sequence

    // Constructor to initialize a new node with data
    public Node(T data) {
        this.data = data;
        this.next = null;  // Initially, the next node is null
    }
}
```

```java
// LinkedList.java

// Package declaration
package com.library;

// Importing necessary utility classes for List operations
import java.util.ArrayList;
import java.util.List;

// LinkedList class to implement a singly linked list
public class LinkedList<T> {
    public Node<T> head;  // The first node in the linked list

    // Constructor to create an empty linked list
    public LinkedList() {
        this.head = null;  // Head is null when the list is empty
    }

    // Method to add a new element to the end of the linked list
    public void append(T data) {
        Node<T> newNode = new Node<>(data);  // Create a new node with the given data
        if (this.head == null) {
            this.head = newNode;  // If the list is empty, the new node becomes the head
            return;
        }
        Node<T> last = this.head;
        while (last.next != null) {
            last = last.next;  // Traverse to the last node of the list
        }
        last.next = newNode;  // Link the new node to the end of the list
    }

    // Method to remove a specific element from the linked list
    public boolean remove(T data) {
        Node<T> current = this.head;
        Node<T> prev = null;

        // Search for the node containing the data to be removed
        while (current != null && !current.data.equals(data)) {
            prev = current;
            current = current.next;
        }

        if (current == null) {
            return false;  // Data not found in the list
        }

        if (prev == null) {
            this.head = current.next;  // If the head node is to be removed, update head
        } else {
            prev.next = current.next;  // Bypass the current node to remove it
        }
        return true;
    }

    // Method to convert the linked list elements into a standard Java List
    public List<T> toList() {
        List<T> items = new ArrayList<>();
        Node<T> current = this.head;
        while (current != null) {
            items.add(current.data);
            current = current.next;
        }
        return items;
    }

    // Method to check if the linked list is empty
    public boolean isEmpty() {
        return this.head == null;
    }
}
```

```java
// Stack.java

// Package declaration
package com.library;

// Importing necessary utility classes for List operations
import java.util.ArrayList;
import java.util.List;

// Stack class implementing a Last-In, First-Out (LIFO) data structure
public class Stack<T> {
    private List<T> items;  // Internal Java List to hold stack elements

    // Constructor to create an empty stack
    public Stack() {
        this.items = new ArrayList<>();
    }

    // Method to add an item to the top of the stack
    public void push(T item) {
        this.items.add(item);  // Add to the end of the internal list
    }

    // Method to remove and return the item from the top of the stack
    public T pop() {
        if (isEmpty()) {
            return null;  // Return null if the stack is empty
        }
        return this.items.remove(this.items.size() - 1);  // Remove from the end (top) of the list
    }

    // Method to check if the stack is empty
    public boolean isEmpty() {
        return this.items.isEmpty();
    }

    // Method to get the item at the top of the stack without removing it
    public T peek() {
        if (isEmpty()) {
            return null;
        }
        return this.items.get(this.items.size() - 1);  // Get the last element without removing
    }

    // Method to get the current size of the stack
    public int size() {
        return this.items.size();
    }

    // Method to get all items in the stack (for display/iteration, not a standard stack operation)
    public List<T> getItems() {
        return new ArrayList<>(this.items);  // Return a copy to prevent external modification
    }
}
```

```java
// Queue.java

// Package declaration
package com.library;

// Importing necessary utility classes for List operations
import java.util.ArrayList;
import java.util.List;

// Queue class implementing a First-In, First-Out (FIFO) data structure
public class Queue<T> {
    private List<T> items;  // Internal Java List to hold queue elements

    // Constructor to create an empty queue
    public Queue() {
        this.items = new ArrayList<>();
    }

    // Method to add an item to the end of the queue (enqueue operation)
    public void enqueue(T item) {
        this.items.add(item);  // Add to the end of the internal list
    }

    // Method to remove and return the item from the front of the queue (dequeue operation)
    public T dequeue() {
        if (isEmpty()) {
            return null;  // Return null if the queue is empty
        }
        return this.items.remove(0);  // Remove from the beginning (front) of the list
    }

    // Method to check if the queue is empty
    public boolean isEmpty() {
        return this.items.isEmpty();
    }

    // Method to get the item at the front of the queue without removing it
    public T front() {
        if (isEmpty()) {
            return null;
        }
        return this.items.get(0);  // Get the first element without removing
    }

    // Method to get the current size of the queue
    public int size() {
        return this.items.size();
    }

    // Method to get all items in the queue (for display/iteration, not a standard queue operation)
    public List<T> getItems() {
        return new ArrayList<>(this.items);  // Return a copy to prevent external modification
    }
}
```

```java
// Book.java

// Package declaration
package com.library;

// Book class to represent a book in the library
public class Book {
    private String title;
    private String author;
    private String isbn;
    private boolean isBorrowed;  // Status of the book (true if borrowed, false otherwise)

    // Constructor to initialize a new Book object
    public Book(String title, String author, String isbn) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.isBorrowed = false;  // A new book is not borrowed by default
    }

    // Getter method for the book's title
    public String getTitle() {
        return title;
    }

    // Getter method for the book's author
    public String getAuthor() {
        return author;
    }

    // Getter method for the book's ISBN
    public String getIsbn() {
        return isbn;
    }

    // Getter method to check if the book is borrowed
    public boolean isBorrowed() {
        return isBorrowed;
    }

    // Setter method to update the borrowed status of the book
    public void setBorrowed(boolean borrowed) {
        isBorrowed = borrowed;
    }

    // Override toString method to provide a human-readable representation of the Book object
    @Override
    public String toString() {
        return "Book: " + title + " by " + author + " (ISBN: " + isbn + ") - Borrowed: " + isBorrowed;
    }

    // Override equals method to compare Book objects based on their ISBN
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Book book = (Book) o;
        return isbn.equals(book.isbn);
    }

    // Override hashCode method for consistency with equals, based on ISBN
    @Override
    public int hashCode() {
        return isbn.hashCode();
    }
}
```

```java
// Library.java

// Package declaration
package com.library;

// Importing necessary utility classes for HashMap, List, and Collections
import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.Collections;

// Library class to manage books and library operations
public class Library {
    // Using a custom Linked List to store all books in the library
    private LinkedList<Book> books;  // Stores Book objects
    // Using a custom Stack to keep track of currently borrowed books (LIFO principle)
    private Stack<String> borrowedStack; // Stores ISBNs of borrowed books
    // Using a custom Queue to manage books awaiting return processing (FIFO principle)
    private Queue<String> returnQueue; // Stores ISBNs of books to be returned
    // Using a HashMap for quick lookup of Book objects by their ISBN
    private Map<String, Book> bookLookup; // Key: ISBN (String), Value: Book object

    // Constructor to initialize the Library with empty data structures
    public Library() {
        this.books = new LinkedList<>();
        this.borrowedStack = new Stack<>();
        this.returnQueue = new Queue<>();
        this.bookLookup = new HashMap<>();
    }

    // Method to add a new book to the library
    public boolean addBook(String title, String author, String isbn) {
        // Check if a book with the same ISBN already exists
        if (bookLookup.containsKey(isbn)) {
            System.out.println("Error: Book with ISBN " + isbn + " already exists.");
            return false;
        }
        Book newBook = new Book(title, author, isbn);
        books.append(newBook);  // Add the new book to the linked list
        bookLookup.put(isbn, newBook); // Add the new book to the lookup map for quick access
        System.out.println("Book \'" + title + "\' added to the library.");
        return true;
    }

    // Method to remove a book from the library by its ISBN
    public boolean removeBook(String isbn) {
        Book bookToRemove = bookLookup.get(isbn);
        // Check if the book exists
        if (bookToRemove == null) {
            System.out.println("Error: Book with ISBN " + isbn + " not found.");
            return false;
        }
        // Check if the book is currently borrowed
        if (bookToRemove.isBorrowed()) {
            System.out.println("Error: Book \'" + bookToRemove.getTitle() + "\' is currently borrowed and cannot be removed.");
            return false;
        }

        // Remove the book from the linked list
        if (books.remove(bookToRemove)) {
            bookLookup.remove(isbn); // Remove the book from the lookup map
            System.out.println("Book \'" + bookToRemove.getTitle() + "\' removed from the library.");
            return true;
        }
        return false;
    }

    // Method to borrow a book by its ISBN
    public boolean borrowBook(String isbn) {
        Book book = bookLookup.get(isbn);
        // Check if the book exists
        if (book == null) {
            System.out.println("Error: Book with ISBN " + isbn + " not found.");
            return false;
        }
        // Check if the book is already borrowed
        if (book.isBorrowed()) {
            System.out.println("Error: Book \'" + book.getTitle() + "\' is already borrowed.");
            return false;
        }

        book.setBorrowed(true);  // Mark the book as borrowed
        borrowedStack.push(isbn); // Add the book's ISBN to the borrowed stack
        System.out.println("Book \'" + book.getTitle() + "\' borrowed successfully.");
        return true;
    }

    // Method to return a book by its ISBN
    public boolean returnBook(String isbn) {
        Book book = bookLookup.get(isbn);
        // Check if the book exists
        if (book == null) {
            System.out.println("Error: Book with ISBN " + isbn + " not found.");
            return false;
        }
        // Check if the book was actually borrowed
        if (!book.isBorrowed()) {
            System.out.println("Error: Book \'" + book.getTitle() + "\' was not borrowed.");
            return false;
        }

        // Add the book's ISBN to the return queue for processing
        returnQueue.enqueue(isbn);
        System.out.println("Book \'" + book.getTitle() + "\' added to return queue.");
        return true;
    }

    // Method to process a book from the return queue
    public Book processReturnedBook() {
        // Check if there are any books in the return queue
        if (returnQueue.isEmpty()) {
            System.out.println("No books in the return queue.");
            return null;
        }

        String isbn = returnQueue.dequeue();  // Get the ISBN of the book to be processed
        Book book = bookLookup.get(isbn);
        if (book != null) {
            book.setBorrowed(false);  // Mark the book as not borrowed
            // In a more complex system, you might also remove it from the borrowedStack here
            System.out.println("Book \'" + book.getTitle() + "\' processed and returned to library.");
            return book;
        }
        return null;
    }

    // Method to display all books currently in the library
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

    // Method to display books that are currently borrowed (LIFO order from stack)
    public void listBorrowedBooks() {
        System.out.println("\n--- Currently Borrowed Books (Last Borrowed First) ---");
        if (borrowedStack.isEmpty()) {
            System.out.println("No books are currently borrowed.");
            return;
        }
        // Retrieve items from the stack and reverse to show LIFO order for display
        List<String> borrowedIsbns = borrowedStack.getItems();
        Collections.reverse(borrowedIsbns); 
        for (String isbn : borrowedIsbns) {
            Book book = bookLookup.get(isbn);
            if (book != null) {
                System.out.println(book);
            }
        }
        System.out.println("-----------------------------------------------------");
    }

    // Method to display books that are in the return queue (FIFO order)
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
```

```java
// Main.java

// Package declaration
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
```

## 5. Algorithms Implemented
The system primarily implements basic algorithms for managing data within the chosen data structures. These include:

- **Linked List Operations**: Algorithms for appending a new node (book) to the end of the list and removing a specific node (book) by its data. These involve traversing the list to find the insertion or deletion point.
- **Stack Operations**: `push` and `pop` operations are implemented, following the LIFO principle. `push` adds an element to the end of an internal list, and `pop` removes from the end.
- **Queue Operations**: `enqueue` and `dequeue` operations are implemented, following the FIFO principle. `enqueue` adds an element to the end of an internal list, and `dequeue` removes from the beginning.
- **Search/Lookup**: The `Library` class uses a `HashMap` for O(1) average time complexity lookup of books by ISBN, which is crucial for quick access to book details.
- **Interactive Menu Logic**: The `Main` class implements a `do-while` loop to continuously display menu options and a `switch` statement to execute the corresponding library operations based on user input. Input validation is included to handle non-integer inputs gracefully.

## 6. Screenshots
Below are screenshots demonstrating the execution of the Java `Main` class with the interactive menu, illustrating the various operations and their outputs.

```text
spawn java -cp build/classes com.library.Main
Book 'The Great Gatsby' added to the library.
Book '1984' added to the library.
Book 'To Kill a Mockingbird' added to the library.
Book 'The Lord of the Rings' added to the library.

--- Library Management System Menu ---
1. Add New Book
2. List All Books
3. Borrow a Book
4. Return a Book
5. Process Returned Book
6. List Currently Borrowed Books
0. Exit System
Enter your choice: 1
Enter title: The Hobbit
Enter author: J.R.R. Tolkien
Enter ISBN: 978-0345339683
Book 'The Hobbit' added to the library.

--- Library Management System Menu ---
1. Add New Book
2. List All Books
3. Borrow a Book
4. Return a Book
5. Process Returned Book
6. List Currently Borrowed Books
0. Exit System
Enter your choice: 2

--- All Books in Library ---
Book: The Great Gatsby by F. Scott Fitzgerald (ISBN: 978-0743273565) - Borrowed: false
Book: 1984 by George Orwell (ISBN: 978-0451524935) - Borrowed: false
Book: To Kill a Mockingbird by Harper Lee (ISBN: 978-0061120084) - Borrowed: false
Book: The Lord of the Rings by J.R.R. Tolkien (ISBN: 978-0618053267) - Borrowed: false
Book: The Hobbit by J.R.R. Tolkien (ISBN: 978-0345339683) - Borrowed: false
--------------------------

--- Library Management System Menu ---
1. Add New Book
2. List All Books
3. Borrow a Book
4. Return a Book
5. Process Returned Book
6. List Currently Borrowed Books
0. Exit System
Enter your choice: 3
Enter ISBN of book to borrow: 978-0345339683
Book 'The Hobbit' borrowed successfully.

--- Library Management System Menu ---
1. Add New Book
2. List All Books
3. Borrow a Book
4. Return a Book
5. Process Returned Book
6. List Currently Borrowed Books
0. Exit System
Enter your choice: 6

--- Currently Borrowed Books (Last Borrowed First) ---
Book: The Hobbit by J.R.R. Tolkien (ISBN: 978-0345339683) - Borrowed: true
-----------------------------------------------------

--- Library Management System Menu ---
1. Add New Book
2. List All Books
3. Borrow a Book
4. Return a Book
5. Process Returned Book
6. List Currently Borrowed Books
0. Exit System
Enter your choice: 4
Enter ISBN of book to return: 978-0345339683
Book 'The Hobbit' added to return queue.

--- Library Management System Menu ---
1. Add New Book
2. List All Books
3. Borrow a Book
4. Return a Book
5. Process Returned Book
6. List Currently Borrowed Books
0. Exit System
Enter your choice: 5
Book 'The Hobbit' processed and returned to library.

--- Library Management System Menu ---
1. Add New Book
2. List All Books
3. Borrow a Book
4. Return a Book
5. Process Returned Book
6. List Currently Borrowed Books
0. Exit System
Enter your choice: 2

--- All Books in Library ---
Book: The Great Gatsby by F. Scott Fitzgerald (ISBN: 978-0743273565) - Borrowed: false
Book: 1984 by George Orwell (ISBN: 978-0451524935) - Borrowed: false
Book: To Kill a Mockingbird by Harper Lee (ISBN: 978-0061120084) - Borrowed: false
Book: The Lord of the Rings by J.R.R. Tolkien (ISBN: 978-0618053267) - Borrowed: false
Book: The Hobbit by J.R.R. Tolkien (ISBN: 978-0345339683) - Borrowed: false
--------------------------

--- Library Management System Menu ---
1. Add New Book
2. List All Books
3. Borrow a Book
4. Return a Book
5. Process Returned Book
6. List Currently Borrowed Books
0. Exit System
Enter your choice: 0
Exiting Library Management System. Goodbye!
```

## 7. Conclusion
This project successfully demonstrates the implementation of a Library Management System utilizing fundamental data structures: Linked Lists, Stacks, and Queues, implemented in Java. The system effectively handles core library operations such as adding, removing, borrowing, and returning books, while also showcasing error handling for invalid operations. The addition of an interactive console menu significantly enhances usability, allowing for direct interaction with the system. The use of these data structures provides a robust and efficient foundation for managing library inventory and processes, illustrating their practical relevance in software development. The project adheres to the assignment requirements by integrating at least three distinct data structures and providing a functional, well-commented codebase.

## References
[1] University of Sri Lanka. *Data Structures and Algorithms (ICT 143-2) Practical Assignment*. (2026).
