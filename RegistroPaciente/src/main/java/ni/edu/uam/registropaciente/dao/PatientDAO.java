package ni.edu.uam.registropaciente.dao;

import ni.edu.uam.registropaciente.models.Patient;
import java.util.ArrayList;
import java.util.List;

public class PatientDAO {
    List<Patient> patients;

    public PatientDAO() {
        patients = new ArrayList<>();
    }

    public void agregarPatient(Patient patient) {
        patients.add(patient);
    }
    public List<Patient> listarPatients(){
        return patients;
    }

}