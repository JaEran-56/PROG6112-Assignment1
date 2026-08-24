/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hospitalpatientadmissionsystem;

/**
 *
 * @author Jaeran De Koker
 */
public class Inpatient extends Patient { //inpatient class that inherits from the patient class
    private String wardNumber;
    private String bedNumber;
    String getbedNumber;
   
    public Inpatient(String patientID, String firstName, String lastName, int patientAge, String gender, String medicalCondition, PatientCategory patientCategory) {
        
        //Using super() to intialise inherited attributes
        super(patientID, firstName, lastName, patientAge, gender, medicalCondition, PatientCategory.INPATIENT);
        
        this.wardNumber = wardNumber;
        this.bedNumber = bedNumber;
    }
    
    public String getWardNumber() {
        return wardNumber;
    }
    
    public String getBedNumber() {
        return bedNumber;
    }
    
    public void setWardNumber() {
        this.wardNumber = wardNumber;
    }
    
    public void setBedNmber() {
        this.bedNumber = bedNumber;
    }
    
    public void displayDetails() {
        super.dislayDetails();
        System.out.println("ward number  : " +wardNumber);
        System.out.println("Bed number   : " + bedNumber);
    }
}