package com.hospital.management;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface DoctorRepository
        extends JpaRepository<DoctorEntity, Long> {

    List<DoctorEntity> findBySpecialization(String specialization);

}