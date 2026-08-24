/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hospitalpatientadmissionsystem;

/**
 *
 * @author Jaeran De Koker
 */
public class Patient {
    
    public enum PatientCategory {
    INPATIENT, 
    OUTPATIENT, 
    EMERGENCY
}
    
    private String patientID;
    private String firstName;
    private String lastName;
    private int patientAge;
    String patientGender;
    String patientMedicalCondition;
    private String patientCategory;
    
    public Patient(String patientID, String firstName, String lastName, int patientAge, String patientGender, String patientMedicalCondition, PatientCategory INPATIENT) {
        this.patientID = patientID;
        this.firstName = firstName;
        this.lastName = lastName;
        this.patientAge = patientAge;
        this.patientGender = patientGender;
        this.patientMedicalCondition = patientMedicalCondition;
        this.patientCategory = patientCategory;
    }
    
    public String getPatientID() {
        return patientID;
    }
    
    public String getFirstName() {
        return firstName;
    }
    
    public String getLastName() {
        return lastName;
    }
    
    public int getPatientAge() {
        return patientAge;
    }
    
    public String getPatientGender() {
        return patientGender;
    }
    
    public String getPatientMedicalCondition() {
        return patientMedicalCondition;
    }
    
    public String getPatientCategory() {
        return patientCategory;
    }
    
    public void setPatientID() {
        this.patientID = patientID;
    }
    
    public void setPatientFirstName(String firstName1) {
        this.firstName = firstName;
    }
    
    public void setPatientLastName(String lastName1) {
        this.lastName = lastName;
    }
    
    public void setPatientAge(int par) {
        this.patientAge = patientAge;
    }
    
    public void setPatientGender(String patientGender1) {
        this.patientGender = patientGender;
    }
    
    public void setPatientMedicalCondition(String stage_3_Bronchitis) {
        this.patientMedicalCondition = patientMedicalCondition;
    }
    
    public void setPatientCategory(String patientCategory1) {
        this.patientCategory = patientCategory;
    }
    
    public void dislayDetails() {
       System.out.println("Patient Information:");
       System.out.println("Patient First Name: " + firstName);
       System.out.println("Patient Last Name: " + lastName);
       System.out.println("Patient Age: " + patientAge);
       System.out.println("Patient Gender: " + patientGender);
       System.out.println("Patient Medical Condition: " + patientMedicalCondition);
       System.out.println("Patient Category; " + patientCategory); 
    }
}
