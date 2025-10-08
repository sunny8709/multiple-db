package com.example.multiple_db.service.service;

import java.util.List;
import java.util.Optional;

import com.example.multiple_db.entity.h2.Patient;

public interface PatientService {
    List<Patient> getAllPatients();
    Optional<Patient> getPatientById(Long id);
    Patient savePatient(Patient patient);
    void deletePatient(Long id);
    long getPatientCount();
}