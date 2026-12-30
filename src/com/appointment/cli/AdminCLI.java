package com.appointment.cli;

import java.util.Scanner;
import com.appointment.services.PatientService;

public class PatientCLI {

    private Scanner sc = new Scanner(System.in);
    private PatientService patientService;

    // Constructor
    public PatientCLI(PatientService patientService) {
        this.patientService = patientService;
    }

    // Patient Registration Menu
    public void registerPatient() {

        System.out.println("\n===== PATIENT REGISTRATION =====");

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        System.out.print("Enter Password: ");
        String password = sc.nextLine();

        System.out.print("Enter Phone: ");
        String phone = sc.nextLine();

        // Call PatientService
        String result = patientService.registerPatient(
            name, email, password, phone
        );

        System.out.println("\n" + result);
    }
}