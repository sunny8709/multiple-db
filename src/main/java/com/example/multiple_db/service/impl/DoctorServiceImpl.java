package com.example.multiple_db.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.multiple_db.entity.mysql.Doctor;
import com.example.multiple_db.repository.mysql.DoctorRepository;
import com.example.multiple_db.service.service.DoctorService;
import jakarta.persistence.EntityNotFoundException;

@Service
public class DoctorServiceImpl implements DoctorService {

    @Autowired
    private DoctorRepository doctorRepository;

    @Override
    public List<Doctor> getAllDoctors() {
        return doctorRepository.findAll();
    }

    @Override
    public Optional<Doctor> getDoctorById(Long id) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("Doctor ID must be a positive number");
        }

        return doctorRepository.findById(id);
    }

    @Override
    public Doctor saveDoctor(Doctor doctor) {
        if (doctor == null) {
            throw new IllegalArgumentException("Doctor cannot be null");
        }

        return doctorRepository.save(doctor);
    }

    @Override
    public void deleteDoctor(Long id) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("Doctor ID must be a positive number");
        }

        if (!doctorRepository.existsById(id)) {
            throw new EntityNotFoundException("Doctor not found with id: " + id);
        }

        doctorRepository.deleteById(id);
    }

    @Override
    public long getDoctorCount() {
        return doctorRepository.count();
    }
}