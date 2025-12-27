package com.example.doctorapp.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "appointments")
public class Appointment {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    private Doctor doctor;

    private String patientName;
    private Integer patientAge;

    @Column(length = 1000)
    private String problemDescription;

    // "Critical", "Mild", "Sustainable", "Normal"
    private String severity;

    // "PENDING", "ARRANGED"
    private String status = "PENDING";

    private LocalDateTime createdAt = LocalDateTime.now();

    public Appointment() {}

    public Appointment(User user, Doctor doctor, String patientName,
                       Integer patientAge, String problemDescription,
                       String severity) {
        this.user = user;
        this.doctor = doctor;
        this.patientName = patientName;
        this.patientAge = patientAge;
        this.problemDescription = problemDescription;
        this.severity = severity;
    }

    // getters + setters

    public Long getId() { return id; }

    public void setId(Long id) { this.id = id; }

    public User getUser() { return user; }

    public void setUser(User user) { this.user = user; }

    public Doctor getDoctor() { return doctor; }

    public void setDoctor(Doctor doctor) { this.doctor = doctor; }

    public String getPatientName() { return patientName; }

    public void setPatientName(String patientName) { this.patientName = patientName; }

    public Integer getPatientAge() { return patientAge; }

    public void setPatientAge(Integer patientAge) { this.patientAge = patientAge; }

    public String getProblemDescription() { return problemDescription; }

    public void setProblemDescription(String problemDescription) { this.problemDescription = problemDescription; }

    public String getSeverity() { return severity; }

    public void setSeverity(String severity) { this.severity = severity; }

    public String getStatus() { return status; }

    public void setStatus(String status) { this.status = status; }

    public LocalDateTime getCreatedAt() { return createdAt; }

    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
