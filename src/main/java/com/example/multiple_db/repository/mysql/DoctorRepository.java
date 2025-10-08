package com.example.multiple_db.repository.mysql;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.example.multiple_db.entity.mysql.Doctor;

@Repository
public interface DoctorRepository extends JpaRepository<Doctor, Long> {
}