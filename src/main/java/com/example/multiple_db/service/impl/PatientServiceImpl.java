package com.example.multiple_db.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.multiple_db.entity.h2.Patient;
import com.example.multiple_db.repository.h2.PatientRepository;
import com.example.multiple_db.service.service.PatientService;
import jakarta.persistence.EntityNotFoundException;

@Service
public class PatientServiceImpl implements PatientService {

    @Autowired
    private PatientRepository patientRepository;

    @Override
    public List<Patient> getAllPatients() {
        return patientRepository.findAll();
    }

    @Override
    public Optional<Patient> getPatientById(Long id) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("Patient ID must be a positive number");
        }
        
        return patientRepository.findById(id);
    }

    @Override
    public Patient savePatient(Patient patient) {
        if (patient == null) {
            throw new IllegalArgumentException("Patient cannot be null");
        }
        
        return patientRepository.save(patient);
    }

    @Override
    public void deletePatient(Long id) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("Patient ID must be a positive number");
        }
        
        if (!patientRepository.existsById(id)) {
            throw new EntityNotFoundException("Patient not found with id: " + id);
        }
        
        patientRepository.deleteById(id);
    }

    @Override
    public long getPatientCount() {
        return patientRepository.count();
    }
}