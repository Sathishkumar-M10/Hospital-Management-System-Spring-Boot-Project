package com.hospital.management;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import io.swagger.v3.oas.annotations.Operation;

@RestController
@RequestMapping("/patients")
@CrossOrigin(origins = "*")
public class PatientController {

    @Autowired
    private PatientService service;

    @Operation(summary = "Save a new patient")
    @PostMapping
    public Patient savePatient(@RequestBody Patient patient) {
        return service.savePatient(patient);
    }

    @Operation(summary = "Get all patients")
    @GetMapping
    public List<Patient> getPatients() {
        return service.getAllPatients();
    }

    @Operation(summary = "Get patients by name")
    @GetMapping("/name/{name}")
    public List<Patient> getPatientsByName(@PathVariable String name) {
        return service.getPatientsByName(name);
    }

    @Operation(summary = "Delete patient by ID")
    @DeleteMapping("/{id}")
    public void deletePatient(@PathVariable Long id) {
        service.deletePatient(id);
    }
}