/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 *
 * @author pragyadhital
 */
public class Appointment implements Comparable<Appointment> {
    private String appointmentId;
    private Patient patient;
    private String patientId;
    private String patientName;
    private String doctorName;
    private String appointmentDate;
    private String appointmentTime;
    private String appointmentType;
    private String reason;
    private String notes;
    private String status; // WAITING, IN_PROGRESS, COMPLETED, CANCELLED
    private LocalDateTime appointmentDateTime;

    public Appointment() {
        this.status = "WAITING";
    }

    public Appointment(Patient patient, String doctorName, String appointmentDate, String appointmentTime, String appointmentType, String reason) {
        this.patient = patient;
        if (patient != null) {
            this.patientId = patient.getPatientId();
            this.patientName = patient.getName();
        }
        this.doctorName = doctorName;
        this.appointmentDate = appointmentDate;
        this.appointmentTime = appointmentTime;
        this.appointmentType = appointmentType;
        this.reason = reason;
        this.notes = reason;
        this.status = "WAITING";
        this.appointmentId = "APT-" + System.currentTimeMillis();
    }

    public String getAppointmentId() {
        return appointmentId;
    }

    public void setAppointmentId(String appointmentId) {
        this.appointmentId = appointmentId;
    }

    public Patient getPatient() {
        return patient;
    }

    public void setPatient(Patient patient) {
        this.patient = patient;
    }

    public String getDoctorName() {
        return doctorName;
    }

    public void setDoctorName(String doctorName) {
        this.doctorName = doctorName;
    }

    public String getAppointmentDate() {
        return appointmentDate;
    }

    public void setAppointmentDate(String appointmentDate) {
        this.appointmentDate = appointmentDate;
    }

    public String getAppointmentTime() {
        return appointmentTime;
    }

    public void setAppointmentTime(String appointmentTime) {
        this.appointmentTime = appointmentTime;
    }

    public String getAppointmentType() {
        return appointmentType;
    }

    public void setAppointmentType(String appointmentType) {
        this.appointmentType = appointmentType;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getPatientId() {
        return patientId;
    }

    public void setPatientId(String patientId) {
        this.patientId = patientId;
    }

    public String getPatientName() {
        return patientName;
    }

    public void setPatientName(String patientName) {
        this.patientName = patientName;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public LocalDateTime getAppointmentDateTime() {
        return appointmentDateTime;
    }

    public void setAppointmentDateTime(LocalDateTime appointmentDateTime) {
        this.appointmentDateTime = appointmentDateTime;
        if (appointmentDateTime != null) {
            this.appointmentDate = appointmentDateTime.toLocalDate().toString();
            this.appointmentTime = appointmentDateTime.toLocalTime().toString();
        }
    }

    /**
     * Get formatted date time string for display
     */
    public String getFormattedDateTime() {
        if (appointmentDateTime != null) {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy hh:mm a");
            return appointmentDateTime.format(formatter);
        }
        return appointmentDate + " " + appointmentTime;
    }

    @Override
    public int compareTo(Appointment other) {
        // Compare by LocalDateTime if available, otherwise by date and time strings
        if (this.appointmentDateTime != null && other.appointmentDateTime != null) {
            return this.appointmentDateTime.compareTo(other.appointmentDateTime);
        }
        
        int dateCompare = this.appointmentDate.compareTo(other.appointmentDate);
        if (dateCompare != 0) {
            return dateCompare;
        }
        return this.appointmentTime.compareTo(other.appointmentTime);
    }
}

