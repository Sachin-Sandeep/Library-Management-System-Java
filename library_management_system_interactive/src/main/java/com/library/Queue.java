// Queue.java
package com.library;

import java.util.ArrayList;
import java.util.List;

// Queue class (FIFO - First In, First Out)
public class Queue<T> {
    private List<T> items;  // Internal Java List to store queue elements

    public Queue() {
        this.items = new ArrayList<>();
    }

    // Add an item to the end of the queue
    public void enqueue(T item) {
        this.items.add(item);
    }

    // Remove and return the item from the front of the queue
    public T dequeue() {
        if (isEmpty()) {
            return null;  // Return null if queue is empty
        }
        return this.items.remove(0);  // Remove from the beginning of the list
    }

    // Check if the queue is empty
    public boolean isEmpty() {
        return this.items.isEmpty();
    }

    // Get the item at the front of the queue without removing it
    public T front() {
        if (isEmpty()) {
            return null;
        }
        return this.items.get(0);
    }

    // Get the size of the queue
    public int size() {
        return this.items.size();
    }

    // Get all items in the queue (for display purposes, not standard queue operation)
    public List<T> getItems() {
        return new ArrayList<>(this.items);
    }
}
