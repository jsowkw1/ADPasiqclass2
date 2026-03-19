package usecase;

import repository.PatientRepository;
import entity.Patient;

public class AddPatientUseCase {

    private PatientRepository repository;

    public AddPatientUseCase(
            PatientRepository repository) {
        this.repository = repository;
    }

    public void execute(
            int id,
            String name,
            int age
    ) {
        Patient p =
                new Patient(id, name, age);

        repository.save(p);
    }
}