package main;

import repositoryImpl.PatientRepositoryImpl;
import usecase.AddPatientUseCase;

public class Main {

    public static void main(String[] args) {

        PatientRepositoryImpl repo =
                new PatientRepositoryImpl();

        AddPatientUseCase useCase =
                new AddPatientUseCase(repo);

        useCase.execute(1,"Nurlybek",19);

    }
}