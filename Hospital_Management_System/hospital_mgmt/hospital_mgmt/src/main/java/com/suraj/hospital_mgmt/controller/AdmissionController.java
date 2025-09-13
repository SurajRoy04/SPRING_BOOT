package com.suraj.hospital_mgmt.controller;

import com.suraj.hospital_mgmt.model.Admission;
import com.suraj.hospital_mgmt.model.Patient;
import com.suraj.hospital_mgmt.model.Doctor;
import com.suraj.hospital_mgmt.service.AdmissionService;
import com.suraj.hospital_mgmt.service.PatientService;
import com.suraj.hospital_mgmt.service.DoctorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/admissions")
public class AdmissionController {

    @Autowired
    private AdmissionService admissionService;

    @Autowired
    private PatientService patientService;

    @Autowired
    private DoctorService doctorService;

    // Admit a patient
    @PostMapping("/admit")
    public Admission admitPatient(@RequestParam Integer patientId, @RequestParam Integer doctorId) {
        Optional<Patient> patient = patientService.getPatientById(patientId);
        Optional<Doctor> doctor = doctorService.getDoctorById(doctorId);

        if (patient.isPresent() && doctor.isPresent()) {
            return admissionService.admitPatient(patient.get(), doctor.get());
        } else {
            throw new RuntimeException("Patient or Doctor not found!");
        }
    }

    // Discharge a patient
    @PutMapping("/discharge/{admissionId}")
    public Admission dischargePatient(@PathVariable Integer admissionId) {
        Admission admission = admissionService.dischargePatient(admissionId);
        if (admission != null) {
            return admission;
        } else {
            throw new RuntimeException("Admission not found!");
        }
    }

    // Get all admissions
    @GetMapping
    public List<Admission> getAllAdmissions() {
        return admissionService.getAllAdmissions();
    }
}
