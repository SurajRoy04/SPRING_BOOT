package com.suraj.hospital_mgmt.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "admissions")
public class Admission {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "patient_id", nullable = false)
    private Patient patient;

    @ManyToOne
    @JoinColumn(name = "doctor_id", nullable = false)
    private Doctor doctor;

    @Column(nullable = false)
    private LocalDate admitDate;

    private LocalDate dischargeDate;

    // Constructors
    public Admission() {}

    public Admission(Patient patient, Doctor doctor, LocalDate admitDate) {
        this.patient = patient;
        this.doctor = doctor;
        this.admitDate = admitDate;
    }

    // Getters & Setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public Patient getPatient() { return patient; }
    public void setPatient(Patient patient) { this.patient = patient; }

    public Doctor getDoctor() { return doctor; }
    public void setDoctor(Doctor doctor) { this.doctor = doctor; }

    public LocalDate getAdmitDate() { return admitDate; }
    public void setAdmitDate(LocalDate admitDate) { this.admitDate = admitDate; }

    public LocalDate getDischargeDate() { return dischargeDate; }
    public void setDischargeDate(LocalDate dischargeDate) { this.dischargeDate = dischargeDate; }

    @Override
    public String toString() {
        return "Admission [id=" + id + ", patient=" + patient.getName() + ", doctor=" + doctor.getName() +
                ", admitDate=" + admitDate + ", dischargeDate=" + dischargeDate + "]";
    }
}
