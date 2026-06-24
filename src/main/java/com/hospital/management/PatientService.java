package com.hospital.management;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PatientService {

    @Autowired
    private PatientRepository repository;

    // Save Patient
    public Patient savePatient(Patient patient) {
        return repository.save(patient);
    }

    // Get All Patients
    public List<Patient> getAllPatients() {
        return repository.findAll();
    }

    // Get Patients By Name
    public List<Patient> getPatientsByName(String name) {
        return repository.findByName(name);
    }

    // Delete Patient
    public void deletePatient(Long id) {
        repository.deleteById(id);
    }
}