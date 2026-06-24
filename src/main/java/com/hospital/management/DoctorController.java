package com.hospital.management;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/doctors")
public class DoctorController {

    @Autowired
    private DoctorService service;

    @Operation(summary = "Save a new doctor")
    @PostMapping
    public DoctorEntity saveDoctor(@Valid @RequestBody DoctorEntity doctor) {
        return service.saveDoctor(doctor);
    }

    @Operation(summary = "Get all doctors")
    @GetMapping
    public List<DoctorEntity> getDoctors() {
        return service.getAllDoctors();
    }

    @Operation(summary = "Get doctor by ID")
    @GetMapping("/{id}")
    public DoctorEntity getDoctorById(@PathVariable Long id) {
        return service.getDoctorById(id);
    }

    @Operation(summary = "Get doctors with pagination")
    @GetMapping("/page")
    public Page<DoctorEntity> getDoctorsByPage(
            @RequestParam int page,
            @RequestParam int size) {

        return service.getDoctorsByPage(page, size);
    }

    @Operation(summary = "Get doctors sorted by name")
    @GetMapping("/sort")
    public List<DoctorEntity> getDoctorsSortedByName() {
        return service.getDoctorsSortedByName();
    }

    @Operation(summary = "Update doctor details")
    @PutMapping("/{id}")
    public DoctorEntity updateDoctor(
            @PathVariable Long id,
            @Valid @RequestBody DoctorEntity doctor) {

        return service.updateDoctor(id, doctor);
    }

    @Operation(summary = "Delete doctor by ID")
    @DeleteMapping("/{id}")
    public String deleteDoctor(@PathVariable Long id) {
        service.deleteDoctor(id);
        return "Doctor deleted successfully";
    }
}