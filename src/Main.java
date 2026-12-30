

import com.appointment.repository.PatientRepository;
import com.appointment.services.PatientService;
import com.appointment.cli.PatientCLI;

public class Main {

    public static void main(String[] args) {

        // Create Repository
        PatientRepository patientRepository = new PatientRepository();

        // Create Service
        PatientService patientService = new PatientService(patientRepository);

        // Create CLI
        PatientCLI patientCLI = new PatientCLI(patientService);

        // Call Registration
        patientCLI.registerPatient();
    }
}