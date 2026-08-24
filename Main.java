/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.hospitalpatientadmissionsystem;

/**
 *
 * @author Jaeran De Koker
 */
import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;
public class Main {

    private static Object patient;
    private static PatientManager patientManager = new PatientManager();
   
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        //Declaration
        String patientID;
        String firstName = null;
        String lastName = null;
        int patientAge = 0;
        String gender = null;
        String medicalCondition = null;
        String patientCategory = null;
        String wardNumber = null;
        
        List<Patient> patientList = new ArrayList<>();
        boolean running = true;
        while(running) {
            System.out.println("==Patient Management System Menu:==");
            System.out.println("1. Register a new patient");
            System.out.println("2. Search for a patient using their Patient ID");
            System.out.println("3. Update an existing patient's details");
            System.out.println("4. Delete a patient's details");
            System.out.println("5. Display all registered patients");
            System.out.println("==Bed Management System Menu:==");
            System.out.println("6. Allocate a bed to an inpatient");
            System.out.println("7. Release a bed when a patient is discharged");
            System.out.println("8. Display the complete ward layout");
            System.out.println("9. Display available beds");
            System.out.println("10. Display occupied beds");
            System.out.println("11. Exit.");
            
            System.out.println("Choose option: ");
            int choice = input.nextInt();
            
            if (choice == 1) {
                System.out.println("-Register a new patient-");
                
                System.out.print("Enter patient ID: ");
                patientID = input.nextLine();
                input.nextLine();
                
                System.out.print("Enter patient first name: ");
                firstName = input.nextLine();
                
                System.out.print("Enter patient last name: ");
                lastName = input.nextLine();
                
                System.out.print("Enter patient age: ");
                patientAge = input.nextInt();
                
                System.out.print("Enter patient gender: ");
                gender = input.nextLine();
                input.nextLine();
                
                System.out.print("Enter patient medical condition: ");
                medicalCondition = input.nextLine();
                
                System.out.print("Enter patient category: 1.Inpatient 2.Outpatient 3.Emergency: ");
                patientCategory = input.nextLine();
                
                Patient patient = null;
                if (patientCategory.equals("1")) {
                    System.out.print("Ward Number: ");
                    wardNumber = input.nextLine();
                    patient = new Patient(patientID, firstName, lastName, patientAge, gender, medicalCondition, Patient.PatientCategory.INPATIENT);
                } else if (patientCategory.equals("2")) {
                    patient = new Patient(patientID, firstName, lastName, patientAge, gender, medicalCondition, Patient.PatientCategory.OUTPATIENT);
                } else if (patientCategory.equals("3")) {
                    patient = new Patient(patientID, firstName, lastName, patientAge, gender, medicalCondition, Patient.PatientCategory.EMERGENCY);
                }
                boolean register = patientManager.registerPatient(patient);
                System.out.println("Patient sccessfully registered!");
                
            } else if (choice == 2) {
                System.out.print("Enter patient ID to search for: ");
                patientID = input.nextLine();
                
                if (patientID == patientID) {
                    System.out.print("Patient found!");
                    System.out.println("First Name: " + firstName);
                    System.out.println("Last Name: " + lastName);
                    System.out.println("Age: " + patientAge);
                    System.out.println("Gender: " + gender);
                    System.out.println("Medical Condition: " + medicalCondition);
                    System.out.println("Category: " + patientCategory);
                } else {
                    System.out.println("Patient not found with ID " + patientID + "!");
                }
                break;
                
            } else if (choice == 3) {
                System.out.println("==Updating Patient Details==");
                System.out.print("Enter new patient first name: ");
                String newName = input.nextLine();
                
                System.out.print("Enter new patient last name: ");
                String newLast = input.nextLine();
                
                System.out.print("Enter new patient age: ");
                int newAge = input.nextInt();
                
                System.out.print("Enter new patient gender: ");
                String newGender = input.nextLine();
                
                System.out.print("Enter new patient medical condition: ");
                String newMedical = input.nextLine();
                
                System.out.print("Enter new patient category (Inpatient, Outpatient or Emergency): ");
                String newCategory = input.nextLine();
                
                //Adding patient to ArrayList
                Patient newPatient = new Patient(newName, newLast, newGender, newAge, newMedical, newCategory, Patient.PatientCategory.INPATIENT);
                System.out.println("/nPatient details succesfully updated!");
                break;
                
            } else if (choice == 4) {
               System.out.print("Enter patient ID to delete: ");
               patientID = input.nextLine();
               boolean delete = patientManager.deletePatient(patientID);
               
               if (patientManager.deletePatient(patientID)) {
                   System.out.println("Patient deleted succesfully!");
               } else {
                   System.out.println("Patient with " + patientID + "not found!");
               }
               break;
               
            } else if (choice == 5) {
                System.out.print("All registered patients:");
                patientManager.displayAllPatients(patient);
                break;
                
            } else if (choice == 6) {
                System.out.print("Enter patient id to allocate a bed to: ");
                patientID = input.nextLine();
                
                patient = patientManager.searchPatient(patientID);
                if (patient != null) {
                    System.out.println("No patient found with ID: " + patientID);
                    break;
                }
                if (!(patient instanceof Inpatient)) {
                    System.out.println("Only inpatients may be allocated a bed.");
                    break;
                }
                if (!patientManager.hasAvailableBeds()) {
                    System.out.println("No beds available!");
                    break;
                }
                System.out.print("Enter Bed Number (e.g.B01): ");
                String bedNumber = input.nextLine();
                boolean success = patientManager.allocateBed(patientID, bedNumber);
                System.out.println(success ? "Bed allocated successfully." : "Could not allocate bed (invalid or already occupied)");
                break;
                
            } else if (choice == 7) {
                System.out.print("Enter patient ID to release: ");
                patientID = input.nextLine();
                
                if (patientManager.releaseBed("P060")) {
                    System.out.println("Bed released successfully.");
                    break;
                } else {
                    System.out.println("Bed not released.");
                    break;
                }
            } else if (choice == 8) {
                System.out.print("Bed Ward Layout:");
                String[][] hospitalBedlayout = new String[4][5];
                patientManager.BedLayout();
                break;
                
            } else if(choice == 9) {
                System.out.println("All available beds: " + patientManager.hasAvailableBeds());
                break;
            } else if (choice == 10) {
                System.out.println("Occupied beds: " + patientManager.getOccupiedBeds());
                break;
            } else if(choice == 11) {
                System.out.println("Good bye!");
                break;
            } else {
                System.out.println("Please enter a number between 1-11");
            }
        }
        input.close();
    }
}