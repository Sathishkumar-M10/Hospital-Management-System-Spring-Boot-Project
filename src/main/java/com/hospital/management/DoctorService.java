package com.hospital.management;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class DoctorService {

    private final DoctorRepository repository;

    public DoctorService(DoctorRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public DoctorEntity saveDoctor(DoctorEntity doctor) {
        return repository.save(doctor);
    }

    public List<DoctorEntity> getAllDoctors() {
        return repository.findAll();
    }

    // Pagination
    public Page<DoctorEntity> getDoctorsByPage(int page, int size) {
        return repository.findAll(PageRequest.of(page, size));
    }

    // Sorting
    public List<DoctorEntity> getDoctorsSortedByName() {
        return repository.findAll(Sort.by("name"));
    }

    public List<DoctorEntity> getDoctorsBySpecialization(String specialization) {
        return repository.findBySpecialization(specialization);
    }

    public DoctorEntity getDoctorById(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                    new ResourceNotFoundException("Doctor not found with id: " + id));
    }

    @Transactional
    public DoctorEntity updateDoctor(Long id, DoctorEntity incomingData) {

        DoctorEntity existingDoctor = getDoctorById(id);

        existingDoctor.setName(incomingData.getName());
        existingDoctor.setSpecialization(incomingData.getSpecialization());
        existingDoctor.setExperience(incomingData.getExperience());
        existingDoctor.setEmail(incomingData.getEmail());

        return repository.save(existingDoctor);
    }

    @Transactional
    public void deleteDoctor(Long id) {
        DoctorEntity doctor = getDoctorById(id);
        repository.delete(doctor);
    }
}