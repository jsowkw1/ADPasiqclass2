package repositoryImpl;

import repository.PatientRepository;
import entity.Patient;

import java.util.ArrayList;
import java.util.List;

public class PatientRepositoryImpl
        implements PatientRepository {

    private List<Patient> patients =
            new ArrayList<>();

    @Override
    public void save(Patient patient) {
        patients.add(patient);
    }

    @Override
    public List<Patient> findAll() {
        return patients;
    }
}