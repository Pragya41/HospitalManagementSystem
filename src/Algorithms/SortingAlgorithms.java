/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Algorithms;

import Model.Patient;
import java.util.ArrayList;

/**
 * Sorting algorithms implementation
 */
public class SortingAlgorithms {

    /**
     * Insertion Sort - O(n^2) time complexity
     * Stable sorting algorithm
     */
    public static void insertionSort(ArrayList<Patient> patients) {
        if (patients == null || patients.size() <= 1) {
            return;
        }

        for (int i = 1; i < patients.size(); i++) {
            Patient key = patients.get(i);
            int j = i - 1;

            // Move elements greater than key one position ahead
            while (j >= 0 && patients.get(j).compareTo(key) > 0) {
                patients.set(j + 1, patients.get(j));
                j--;
            }
            patients.set(j + 1, key);
        }
    }

    /**
     * Selection Sort - O(n^2) time complexity
     * Unstable sorting algorithm
     */
    public static void selectionSort(ArrayList<Patient> patients) {
        if (patients == null || patients.size() <= 1) {
            return;
        }

        for (int i = 0; i < patients.size() - 1; i++) {
            int minIndex = i;

            // Find minimum element in remaining unsorted array
            for (int j = i + 1; j < patients.size(); j++) {
                if (patients.get(j).compareTo(patients.get(minIndex)) < 0) {
                    minIndex = j;
                }
            }

            // Swap the found minimum element with the first element
            if (minIndex != i) {
                Patient temp = patients.get(i);
                patients.set(i, patients.get(minIndex));
                patients.set(minIndex, temp);
            }
        }
    }

    /**
     * Merge Sort - O(n log n) time complexity
     * Stable sorting algorithm using divide and conquer
     */
    public static void mergeSort(ArrayList<Patient> patients) {
        if (patients == null || patients.size() <= 1) {
            return;
        }
        mergeSortHelper(patients, 0, patients.size() - 1);
    }

    private static void mergeSortHelper(ArrayList<Patient> patients, int left, int right) {
        if (left < right) {
            int mid = left + (right - left) / 2;

            // Sort first and second halves
            mergeSortHelper(patients, left, mid);
            mergeSortHelper(patients, mid + 1, right);

            // Merge the sorted halves
            merge(patients, left, mid, right);
        }
    }

    private static void merge(ArrayList<Patient> patients, int left, int mid, int right) {
        // Create temporary arrays
        ArrayList<Patient> leftArray = new ArrayList<>();
        ArrayList<Patient> rightArray = new ArrayList<>();

        // Copy data to temporary arrays
        for (int i = left; i <= mid; i++) {
            leftArray.add(patients.get(i));
        }
        for (int j = mid + 1; j <= right; j++) {
            rightArray.add(patients.get(j));
        }

        // Merge the temporary arrays back into patients
        int i = 0, j = 0, k = left;

        while (i < leftArray.size() && j < rightArray.size()) {
            if (leftArray.get(i).compareTo(rightArray.get(j)) <= 0) {
                patients.set(k, leftArray.get(i));
                i++;
            } else {
                patients.set(k, rightArray.get(j));
                j++;
            }
            k++;
        }

        // Copy remaining elements of leftArray
        while (i < leftArray.size()) {
            patients.set(k, leftArray.get(i));
            i++;
            k++;
        }

        // Copy remaining elements of rightArray
        while (j < rightArray.size()) {
            patients.set(k, rightArray.get(j));
            j++;
            k++;
        }
    }

    /**
     * Sort patients in descending order (Z-A)
     */
    public static void reverseSort(ArrayList<Patient> patients) {
        if (patients == null || patients.size() <= 1) {
            return;
        }
        mergeSort(patients);
        // Reverse the list
        int left = 0;
        int right = patients.size() - 1;
        while (left < right) {
            Patient temp = patients.get(left);
            patients.set(left, patients.get(right));
            patients.set(right, temp);
            left++;
            right--;
        }
    }
}
