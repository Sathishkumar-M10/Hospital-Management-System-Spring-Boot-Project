package com.hospital.management;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import io.swagger.v3.oas.annotations.Operation;

@RestController
@RequestMapping("/appointments")
public class AppointmentController {

    @Autowired
    private AppointmentService service;

    @Operation(summary = "Create a new appointment")
    @PostMapping
    public AppointmentEntity saveAppointment(
            @RequestBody AppointmentEntity appointment) {
        return service.saveAppointment(appointment);
    }

    @Operation(summary = "Get all appointments")
    @GetMapping
    public List<AppointmentEntity> getAppointments() {
        return service.getAllAppointments();
    }

    @Operation(summary = "Delete appointment by ID")
    @DeleteMapping("/{id}")
    public void deleteAppointment(@PathVariable Long id) {
        service.deleteAppointment(id);
    }
}