
package com.appointment.repository;

import com.appointment.models.Patient;
import java.util.ArrayList;

public class PatientRepository {

    private ArrayList<Patient> patients = new ArrayList<>();

    // Save Patient
    public void savePatient(Patient patient) {
        patients.add(patient);
    }

    // Find Patient by Email
    public Patient findByEmail(String email) {

        for (Patient patient : patients) {

            if (patient.getEmail().equalsIgnoreCase(email)) {
                return patient;
            }
        }

        return null;
    }

    // Get All Patients
    public ArrayList<Patient> getAllPatients() {
        return patients;
    }
}
