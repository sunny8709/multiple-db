package com.example.multiple_db.controller;

import com.example.multiple_db.entity.h2.Patient;
import com.example.multiple_db.entity.mysql.Doctor;
import com.example.multiple_db.service.service.PatientService;
import com.example.multiple_db.service.service.DoctorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/hospital")
public class HospitalController {

    @Autowired
    private PatientService patientService;
    
    @Autowired
    private DoctorService doctorService;

    // ========== PATIENT ENDPOINTS ==========
    
    @GetMapping("/patients")
    public List<Patient> getAllPatients() {
        return patientService.getAllPatients();
    }

    @GetMapping("/patients/{id}")
    public ResponseEntity<Patient> getPatientById(@PathVariable Long id) {
        Optional<Patient> patient = patientService.getPatientById(id);
        return patient.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/patients")
    public ResponseEntity<Map<String, Object>> createPatient(@RequestBody Patient patient) {
        Patient savedPatient = patientService.savePatient(patient);
        List<Doctor> availableDoctors = doctorService.getAllDoctors();
        
        Map<String, Object> response = new HashMap<>();
        response.put("patient", savedPatient);
        response.put("availableDoctors", availableDoctors);
        response.put("message", "Patient registered successfully! Here are available doctors:");
        
        return ResponseEntity.ok(response);
    }

    @PutMapping("/patients/{id}")
    public ResponseEntity<Patient> updatePatient(@PathVariable Long id, @RequestBody Patient patient) {
        Optional<Patient> existingPatient = patientService.getPatientById(id);
        if (existingPatient.isPresent()) {
            patient.setId(id);
            return ResponseEntity.ok(patientService.savePatient(patient));
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/patients/{id}")
    public ResponseEntity<Void> deletePatient(@PathVariable Long id) {
        Optional<Patient> patient = patientService.getPatientById(id);
        if (patient.isPresent()) {
            patientService.deletePatient(id);
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/patients/count")
    public long getPatientCount() {
        return patientService.getPatientCount();
    }

    // ========== DOCTOR ENDPOINTS ==========
    
    @GetMapping("/doctors")
    public List<Doctor> getAllDoctors() {
        return doctorService.getAllDoctors();
    }

    @GetMapping("/doctors/{id}")
    public ResponseEntity<Doctor> getDoctorById(@PathVariable Long id) {
        Optional<Doctor> doctor = doctorService.getDoctorById(id);
        return doctor.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/doctors")
    public Doctor createDoctor(@RequestBody Doctor doctor) {
        return doctorService.saveDoctor(doctor);
    }

    @PutMapping("/doctors/{id}")
    public ResponseEntity<Doctor> updateDoctor(@PathVariable Long id, @RequestBody Doctor doctor) {
        Optional<Doctor> existingDoctor = doctorService.getDoctorById(id);
        if (existingDoctor.isPresent()) {
            doctor.setId(id);
            return ResponseEntity.ok(doctorService.saveDoctor(doctor));
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/doctors/{id}")
    public ResponseEntity<Void> deleteDoctor(@PathVariable Long id) {
        Optional<Doctor> doctor = doctorService.getDoctorById(id);
        if (doctor.isPresent()) {
            doctorService.deleteDoctor(id);
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/doctors/count")
    public long getDoctorCount() {
        return doctorService.getDoctorCount();
    }

    // ========== COMBINED ENDPOINTS ==========
    
    @GetMapping("/dashboard")
    public Map<String, Object> getDashboard() {
        Map<String, Object> dashboard = new HashMap<>();
        dashboard.put("totalPatients", patientService.getPatientCount());
        dashboard.put("totalDoctors", doctorService.getDoctorCount());
        dashboard.put("recentPatients", patientService.getAllPatients());
        dashboard.put("availableDoctors", doctorService.getAllDoctors());
        return dashboard;
    }
    
    @GetMapping("/doctors/by-specialist/{specialist}")
    public List<Doctor> getDoctorsBySpecialist(@PathVariable String specialist) {
        return doctorService.getAllDoctors().stream()
                .filter(doctor -> doctor.getDoctorSpecialist() != null && 
                        doctor.getDoctorSpecialist().toLowerCase().contains(specialist.toLowerCase()))
                .toList();
    }
}