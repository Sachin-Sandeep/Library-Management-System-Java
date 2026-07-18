// Node.java
package com.library;

// Node class for Linked List
public class Node<T> {
    public T data;  // Stores the data for the node
    public Node<T> next;  // Pointer to the next node in the list

    public Node(T data) {
        this.data = data;
        this.next = null;
    }
}
