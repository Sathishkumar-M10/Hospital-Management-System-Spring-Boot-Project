package com.hospital.management;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AppointmentService {

    @Autowired
    private AppointmentRepository repository;

    // Save Appointment
    public AppointmentEntity saveAppointment(AppointmentEntity appointment) {
        return repository.save(appointment);
    }

    // Get All Appointments
    public List<AppointmentEntity> getAllAppointments() {
        return repository.findAll();
    }

    // Delete Appointment
    public void deleteAppointment(Long id) {
        repository.deleteById(id);
    }
}