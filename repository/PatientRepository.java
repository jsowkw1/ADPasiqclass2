package repository;

import entity.Patient;
import java.util.List;

public interface PatientRepository {

    void save(Patient patient);

    List<Patient> findAll();
}