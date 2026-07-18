// Stack.java
package com.library;

import java.util.ArrayList;
import java.util.List;

// Stack class (LIFO - Last In, First Out)
public class Stack<T> {
    private List<T> items;  // Internal Java List to store stack elements

    public Stack() {
        this.items = new ArrayList<>();
    }

    // Add an item to the top of the stack
    public void push(T item) {
        this.items.add(item);
    }

    // Remove and return the item from the top of the stack
    public T pop() {
        if (isEmpty()) {
            return null;  // Return null if stack is empty
        }
        return this.items.remove(this.items.size() - 1);
    }

    // Check if the stack is empty
    public boolean isEmpty() {
        return this.items.isEmpty();
    }

    // Get the item at the top of the stack without removing it
    public T peek() {
        if (isEmpty()) {
            return null;
        }
        return this.items.get(this.items.size() - 1);
    }

    // Get the size of the stack
    public int size() {
        return this.items.size();
    }

    // Get all items in the stack (for display purposes, not standard stack operation)
    public List<T> getItems() {
        return new ArrayList<>(this.items);
    }
}
