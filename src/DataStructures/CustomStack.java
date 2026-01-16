/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DataStructures;

import java.util.ArrayList;

/**
 * Custom Stack implementation using ArrayList
 * LIFO (Last In First Out) data structure
 */
public class CustomStack<T> {
    private ArrayList<T> stack;

    public CustomStack() {
        stack = new ArrayList<>();
    }

    /**
     * Push an element onto the stack
     */
    public void push(T item) {
        stack.add(item);
    }

    /**
     * Pop and return the top element from the stack
     */
    public T pop() {
        if (isEmpty()) {
            throw new RuntimeException("Stack is empty");
        }
        return stack.remove(stack.size() - 1);
    }

    /**
     * Peek at the top element without removing it
     */
    public T peek() {
        if (isEmpty()) {
            throw new RuntimeException("Stack is empty");
        }
        return stack.get(stack.size() - 1);
    }

    /**
     * Check if stack is empty
     */
    public boolean isEmpty() {
        return stack.isEmpty();
    }

    /**
     * Get the size of the stack
     */
    public int size() {
        return stack.size();
    }

    /**
     * Clear all elements from the stack
     */
    public void clear() {
        stack.clear();
    }

    /**
     * Get all elements as a list (for display purposes)
     */
    public ArrayList<T> getAllElements() {
        return new ArrayList<>(stack);
    }
}
