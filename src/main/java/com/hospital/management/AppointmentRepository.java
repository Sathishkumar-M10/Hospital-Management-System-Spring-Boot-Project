package com.hospital.management;

import org.springframework.data.jpa.repository.JpaRepository;

public interface AppointmentRepository
        extends JpaRepository<AppointmentEntity, Long> {

}