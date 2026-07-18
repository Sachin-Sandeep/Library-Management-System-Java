# Library Management System (Java)

Author: [T.G.S.S.Pushpakumara]
Index Number: [UWU/ICT/24/022]
Module: Data Structures and Algorithms (ICT 143-2) - Uva Wellassa University

## Description
This project implements a basic Library Management System using Java. It demonstrates the practical application of several fundamental data structures, including Linked Lists, Stacks, and Queues, to manage books and their borrowing/returning processes. The system now features an interactive console menu for easy operation.

## Features
- **Interactive Console Menu**: User-friendly interface to perform library operations.
- Add new books to the library.
- Remove books from the library.
- Borrow books, marking them as unavailable.
- Return books, making them available again.
- List all books currently in the library.
- List books that are currently borrowed.
- List books awaiting return processing.

## Data Structures Used
- **Linked List**: Used to store the collection of `Book` objects, allowing for efficient insertion and deletion of books.
- **Stack**: Used to keep track of borrowed books, following a Last-In, First-Out (LIFO) principle. This can be conceptualized as the last book borrowed being the first one considered for return (though actual return logic might differ).
- **Queue**: Used to manage books that have been returned by users and are awaiting processing to be officially re-shelved. This follows a First-In, First-Out (FIFO) principle.
- **HashMap**: Used for quick lookup of `Book` objects by their ISBN, providing efficient access to book details.

## Setup and Usage

### Prerequisites
- Java Development Kit (JDK) 17 or higher installed on your system.
- A Java IDE (e.g., IntelliJ IDEA, Eclipse) or command-line tools.

### Installation
1. Clone the repository (or download the Java source files).
2. Navigate to the project root directory.

### Running the Application
To compile and run the interactive Library Management System from the command line:

```bash
mkdir -p build/classes
javac -d build/classes src/main/java/com/library/*.java
java -cp build/classes com.library.Main
```

Once the application starts, you will be presented with a menu of options to interact with the library system.

## Code Structure
- `src/main/java/com/library/Node.java`: Represents a node in the `LinkedList`.
- `src/main/java/com/library/LinkedList.java`: Implements a singly linked list.
- `src/main/java/com/library/Stack.java`: Implements a stack data structure.
- `src/main/java/com/library/Queue.java`: Implements a queue data structure.
- `src/main/java/com/library/Book.java`: Represents a book with properties like title, author, ISBN, and borrowed status.
- `src/main/java/com/library/Library.java`: Manages the collection of books using the implemented data structures and provides methods for library operations.
- `src/main/java/com/library/Main.java`: Contains the interactive menu and demonstration code for the library system.


