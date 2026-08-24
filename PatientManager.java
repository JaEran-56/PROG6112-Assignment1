/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hospitalpatientadmissionsystem;

/**
 *
 * @author Jaeran De Koker
 */
import static com.mycompany.hospitalpatientadmissionsystem.PatientCategory.INPATIENT;
import java.util.ArrayList;
class PatientManager {
    
    private static final int totalBeds = 20;
    private static ArrayList<Patient> patientList;
    private static String[][] bed;
    Patient patient;
    
    public PatientManager() {
        this.patientList = new ArrayList<>();
        this.bed = new String[4][5];
    }
    
    //Feature 1: Patient Management System
    public boolean registerPatient(Patient patient) {
        if (patient != null) {
            return true;
        }
        if (patient == null) {
          return false;
        }
        patientList.add(patient);
        return true;
    }
    
    public void updatePatient(String patientID, String firstName, String lastName, int patientAge, String patientGender, String patientMedicalCondition, String patientCategory) {
        Patient patient = searchPatient(patientID);
        
        if (patient != null) {
            patient.setPatientFirstName(firstName);
            patient.setPatientLastName(lastName);
            patient.setPatientAge(patientAge);
            patient.setPatientGender(patientGender);
            patient.setPatientMedicalCondition(patientMedicalCondition);
            patient.setPatientCategory(patientCategory);
        }
    }
    
    public Patient searchPatient(String patientID) {
        for (Patient patientList : patientList) {
            if (patient.getPatientID().equals(patientID)) {
                return patient;
            }
        }
        return null;
    }

    public boolean deletePatient(String patientID) {
        Patient patient = null;
        if (patient == null) {
            return false;
        }
        patientList.remove(patient);
        return true;
    }

    public static ArrayList<Patient> displayAllPatients(Object patient) {
            return patientList;
    }

    //Feature 2: Bed Management System
    public static boolean allocateBed(String inpatient, String bedNumber) {
        
        return false;
        
    }

    public boolean releaseBed(String p060) {
        Object inpatient = null;
        if (inpatient == null) {
        return false;
    }
        return true;
    }

    public static void BedLayout() {
        System.out.println("Bed Layout: 4x5");
        String[][] bed = new String[4][5];
    }

    public boolean hasAvailableBeds() {
        System.out.println("=/nAvailable Beds:=");
        for (String[] occupy : bed) {
            if (occupy == null) {
                return true;
            }
        }
        return false;
    }

    public boolean getOccupiedBeds() {
        for (String[] occupancy : bed) {
            if (occupancy != null) {
                return true;
            }
        }
        return false;
    }

    public void displayAllPatients() {
        if (patientList == null) {
            System.out.println("No patients found!");
        }
        for (Patient patient : patientList) {
            System.out.println(patient);
        }
    }

    public int occupancyPercentage() {
        int occupied = 0;
        int totalbeds = 20;
        
        for (Patient patient : patientList) {
            if (patient instanceof Inpatient) {
                Inpatient inpatient = (Inpatient) patient;
            if (inpatient.getBedNumber() != null) {
                return occupied++;
            }
        }
        }
        return (occupied * 100) / totalbeds;
    }

    public int getTotalPatients() {
        return patientList.size();
    }
}