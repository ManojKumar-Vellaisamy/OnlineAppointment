package com.appointment.cli;

import com.appointment.services.PatientService;
import java.util.Scanner;

public class PatientCLI {PS C:\Users\Manojkumar\Desktop\V.MANOJKUMAR\OnlineAppointentBooking> javac -d bin -sourcepath src src\Main.java
src\com\appointment\cli\PatientCLI.java:12: error: invalid method declaration; return type required
    public PatientCLI(PatientService patientService) {
           ^
src\com\appointment\cli\PatientCLI.java:6: error: class Patientcli is public, should be declared in a file named Patientcli.java
public class Patientcli {
       ^
src\Main.java:5: error: cannot access PatientCLI
import com.appointment.cli.PatientCLI;
                          ^
  bad source file: src\com\appointment\cli\PatientCLI.java
    file does not contain class com.appointment.cli.PatientCLI
    Please remove or make sure it appears in the correct subdirectory of the sourcepath.
src\Main.java:18: error: cannot find symbol
        PatientCLI patientCLI = new PatientCLI(patientService);
        ^
  symbol:   class PatientCLI
  location: class Main
src\Main.java:18: error: cannot find symbol
        PatientCLI patientCLI = new PatientCLI(patientService);
                                    ^
  symbol:   class PatientCLI
  location: class Main
5 errors
PS C:\Users\Manojkumar\Desktop\V.MANOJKUMAR\OnlineAppointentBooking> 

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