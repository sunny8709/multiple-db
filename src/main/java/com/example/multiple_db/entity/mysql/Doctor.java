package com.example.multiple_db.entity.mysql;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "doctors")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Doctor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "doctor_name", nullable = false)
    @JsonProperty("doctor_name")
    private String doctorName;
    
    @Column(name = "doctor_specialist")
    @JsonProperty("doctor_specialist")
    private String doctorSpecialist;
    
    @Column(name = "doctor_phone_number")
    @JsonProperty("doctor_phone_number")
    private Long doctorPhoneNumber;
}