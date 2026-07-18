// LinkedList.java
package com.library;

import java.util.ArrayList;
import java.util.List;

// Linked List class
public class LinkedList<T> {
    public Node<T> head;  // Head of the linked list, initially empty

    public LinkedList() {
        this.head = null;
    }

    // Add a new item to the end of the linked list
    public void append(T data) {
        Node<T> newNode = new Node<>(data);
        if (this.head == null) {
            this.head = newNode;  // If list is empty, new node becomes the head
            return;
        }
        Node<T> last = this.head;
        while (last.next != null) {
            last = last.next;  // Traverse to the end of the list
        }
        last.next = newNode;  // Add new node at the end
    }

    // Remove an item from the linked list
    public boolean remove(T data) {
        Node<T> current = this.head;
        Node<T> prev = null;

        while (current != null && !current.data.equals(data)) {
            prev = current;
            current = current.next;
        }

        if (current == null) {
            return false;  // Item not found
        }

        if (prev == null) {
            this.head = current.next;  // If item is head, update head
        } else {
            prev.next = current.next;  // Bypass the current node
        }
        return true;
    }

    // Convert linked list to a Java List for easy iteration/display
    public List<T> toList() {
        List<T> items = new ArrayList<>();
        Node<T> current = this.head;
        while (current != null) {
            items.add(current.data);
            current = current.next;
        }
        return items;
    }

    // Check if the linked list is empty
    public boolean isEmpty() {
        return this.head == null;
    }
}
