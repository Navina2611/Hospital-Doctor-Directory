package com.example.hospital.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.hospital.Modal.Doctor;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {

}
