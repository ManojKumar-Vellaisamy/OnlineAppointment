package com.appointment.services;

import com.appointment.models.Patient;
import com.appointment.repository.PatientRepository;

public class PatientService {

    private PatientRepository patientRepository;
    private int patientIdCounter = 1;

    // Constructor
    public PatientService(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    // Patient Registration
    public String registerPatient(String name, String email,
                                  String password, String phone) {

        // Check empty fields
        if (name.isEmpty() || email.isEmpty() ||
            password.isEmpty() || phone.isEmpty()) {

            return "All fields are required!";
        }

        // Check email format
        if (!email.contains("@")) {
            return "Invalid email address!";
        }

        // Check duplicate email
        if (patientRepository.findByEmail(email) != null) {
            return "Email already registered!";
        }

        // Create Patient object
        Patient patient = new Patient(
            patientIdCounter, name, email, password, phone
        );

        // Save Patient in Repository
        patientRepository.savePatient(patient);

        // Increase Patient ID
        patientIdCounter++;

        return "Patient registered successfully!";
    }
}