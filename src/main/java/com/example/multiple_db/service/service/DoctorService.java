package com.example.multiple_db.service.service;

import java.util.List;
import java.util.Optional;

import com.example.multiple_db.entity.mysql.Doctor;

public interface DoctorService {
    List<Doctor> getAllDoctors();

    Optional<Doctor> getDoctorById(Long id);

    Doctor saveDoctor(Doctor doctor);

    void deleteDoctor(Long id);

    long getDoctorCount();
}