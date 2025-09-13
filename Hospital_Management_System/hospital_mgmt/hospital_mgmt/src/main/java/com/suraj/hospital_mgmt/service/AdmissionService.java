package com.suraj.hospital_mgmt.service;

import com.suraj.hospital_mgmt.model.Admission;
import com.suraj.hospital_mgmt.model.Patient;
import com.suraj.hospital_mgmt.model.Doctor;
import com.suraj.hospital_mgmt.repository.AdmissionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class AdmissionService {

    @Autowired
    private AdmissionRepository admissionRepository;

    // Admit a patient
    public Admission admitPatient(Patient patient, Doctor doctor) {
        Admission admission = new Admission();
        admission.setPatient(patient);
        admission.setDoctor(doctor);
        admission.setAdmitDate(LocalDate.now());
        return admissionRepository.save(admission);
    }

    // Discharge a patient
    public Admission dischargePatient(Integer admissionId) {
        Optional<Admission> admissionOpt = admissionRepository.findById(admissionId);
        if (admissionOpt.isPresent()) {
            Admission admission = admissionOpt.get();
            admission.setDischargeDate(LocalDate.now());
            return admissionRepository.save(admission);
        }
        return null;
    }

    // Get admission by ID
    public Optional<Admission> getAdmissionById(Integer id) {
        return admissionRepository.findById(id);
    }

    // Get all admissions
    public List<Admission> getAllAdmissions() {
        return admissionRepository.findAll();
    }

    // Delete an admission record
    public void deleteAdmission(Integer id) {
        admissionRepository.deleteById(id);
    }
}
