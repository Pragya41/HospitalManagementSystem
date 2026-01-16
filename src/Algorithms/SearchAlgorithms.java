/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Algorithms;

import Model.Patient;
import java.util.ArrayList;

/**
 * Search algorithms implementation
 */
public class SearchAlgorithms {

    /**
     * Linear Search - O(n) time complexity
     * Searches for partial matches in patient name, ID, or disease
     * Returns list of matching patients
     */
    public static ArrayList<Patient> linearSearch(ArrayList<Patient> patients, String searchTerm) {
        ArrayList<Patient> results = new ArrayList<>();

        if (patients == null || searchTerm == null || searchTerm.trim().isEmpty()) {
            return results;
        }

        String lowerSearchTerm = searchTerm.toLowerCase().trim();

        for (Patient patient : patients) {
            // Search in name (partial match)
            if (patient.getName() != null && patient.getName().toLowerCase().contains(lowerSearchTerm)) {
                results.add(patient);
                continue;
            }

            // Search in patient ID (partial match)
            if (patient.getPatientId() != null && patient.getPatientId().toLowerCase().contains(lowerSearchTerm)) {
                results.add(patient);
                continue;
            }

            // Search in disease (partial match)
            if (patient.getDisease() != null && patient.getDisease().toLowerCase().contains(lowerSearchTerm)) {
                results.add(patient);
                continue;
            }

            // Search in phone (exact match)
            if (patient.getPhone() != null && patient.getPhone().equals(searchTerm)) {
                results.add(patient);
            }
        }

        return results;
    }

    /**
     * Binary Search - O(log n) time complexity
     * Requires sorted list and searches for exact match by patient name
     * Returns the patient if found, null otherwise
     */
    public static Patient binarySearch(ArrayList<Patient> patients, String searchTerm) {
        if (patients == null || patients.isEmpty() || searchTerm == null || searchTerm.trim().isEmpty()) {
            return null;
        }

        // First, ensure the list is sorted
        ArrayList<Patient> sortedList = new ArrayList<>(patients);
        SortingAlgorithms.mergeSort(sortedList);

        int left = 0;
        int right = sortedList.size() - 1;
        String lowerSearchTerm = searchTerm.toLowerCase().trim();

        while (left <= right) {
            int mid = left + (right - left) / 2;
            Patient midPatient = sortedList.get(mid);
            String midName = midPatient.getName() != null ? midPatient.getName().toLowerCase() : "";

            // Check for exact match
            if (midName.equals(lowerSearchTerm)) {
                return midPatient;
            }

            // If search term is smaller, search left half
            if (midName.compareTo(lowerSearchTerm) > 0) {
                right = mid - 1;
            } else {
                // If search term is larger, search right half
                left = mid + 1;
            }
        }

        return null; // Not found
    }

    /**
     * Binary search for patient ID (exact match)
     */
    public static Patient binarySearchById(ArrayList<Patient> patients, String patientId) {
        if (patients == null || patients.isEmpty() || patientId == null || patientId.trim().isEmpty()) {
            return null;
        }

        // Sort by patient ID first
        ArrayList<Patient> sortedList = new ArrayList<>(patients);
        sortedList.sort((p1, p2) -> {
            String id1 = p1.getPatientId() != null ? p1.getPatientId() : "";
            String id2 = p2.getPatientId() != null ? p2.getPatientId() : "";
            return id1.compareTo(id2);
        });

        int left = 0;
        int right = sortedList.size() - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;
            Patient midPatient = sortedList.get(mid);
            String midId = midPatient.getPatientId() != null ? midPatient.getPatientId() : "";

            if (midId.equals(patientId)) {
                return midPatient;
            }

            if (midId.compareTo(patientId) > 0) {
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }

        return null;
    }
}
