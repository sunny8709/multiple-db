package com.example.multiple_db.entity.h2;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "patients")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Patient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "patient_name", nullable = false)
    private String patientName;
    
    @Column(name = "patient_address")
    private String patientAddress;
    
    @Column(name = "patient_email")
    private String patientEmail;
    
    @Column(name = "patient_phone")
    private Long patientPhone;
    
    @Column(name = "patient_gender")
    private String patientGender;
    
    @Column(name = "patient_age")
    private Integer patientAge;
    
    @Column(name = "symptoms")
    private String symptoms;
}