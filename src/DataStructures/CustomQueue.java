/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DataStructures;

import java.util.ArrayList;

/**
 * Custom Queue implementation using ArrayList
 * FIFO (First In First Out) data structure
 */
public class CustomQueue<T> {
    private ArrayList<T> queue;

    public CustomQueue() {
        queue = new ArrayList<>();
    }

    /**
     * Enqueue an element to the rear of the queue
     */
    public void enqueue(T item) {
        queue.add(item);
    }

    /**
     * Dequeue and return the front element from the queue
     */
    public T dequeue() {
        if (isEmpty()) {
            throw new RuntimeException("Queue is empty");
        }
        return queue.remove(0);
    }

    /**
     * Peek at the front element without removing it
     */
    public T peek() {
        if (isEmpty()) {
            throw new RuntimeException("Queue is empty");
        }
        return queue.get(0);
    }

    /**
     * Check if queue is empty
     */
    public boolean isEmpty() {
        return queue.isEmpty();
    }

    /**
     * Get the size of the queue
     */
    public int size() {
        return queue.size();
    }

    /**
     * Clear all elements from the queue
     */
    public void clear() {
        queue.clear();
    }

    /**
     * Get all elements as a list (for display purposes)
     */
    public ArrayList<T> getAllElements() {
        return new ArrayList<>(queue);
    }

    /**
     * Get element at specific index
     */
    public T get(int index) {
        if (index < 0 || index >= queue.size()) {
            throw new IndexOutOfBoundsException("Index out of bounds");
        }
        return queue.get(index);
    }
}
