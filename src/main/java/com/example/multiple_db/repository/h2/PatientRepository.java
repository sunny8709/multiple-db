package com.example.multiple_db.repository.h2;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.example.multiple_db.entity.h2.Patient;

@Repository
public interface PatientRepository extends JpaRepository<Patient, Long> {
}