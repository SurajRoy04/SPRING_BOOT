package com.suraj.hospital_mgmt;

import com.suraj.hospital_mgmt.model.Doctor;
import com.suraj.hospital_mgmt.model.Patient;
import com.suraj.hospital_mgmt.model.Admission;
import com.suraj.hospital_mgmt.service.DoctorService;
import com.suraj.hospital_mgmt.service.PatientService;
import com.suraj.hospital_mgmt.service.AdmissionService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Optional;
import java.util.Scanner;

@Component
public class HospitalConsoleApp implements CommandLineRunner {

    private final DoctorService doctorService;
    private final PatientService patientService;
    private final AdmissionService admissionService;

    public HospitalConsoleApp(DoctorService doctorService,
                              PatientService patientService,
                              AdmissionService admissionService) {
        this.doctorService = doctorService;
        this.patientService = patientService;
        this.admissionService = admissionService;
    }

    @Override
    public void run(String... args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n===== HOSPITAL MANAGEMENT SYSTEM =====");
            System.out.println("1. Doctor Section");
            System.out.println("2. Patient Section");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");
            int mainChoice = sc.nextInt();
            sc.nextLine();

            switch (mainChoice) {
                case 1 -> doctorMenu(sc);
                case 2 -> patientMenu(sc);
                case 0 -> {
                    System.out.println("Exiting...");
                    return;
                }
                default -> System.out.println("Invalid choice!");
            }
        }
    }

    private void doctorMenu(Scanner sc) {
        System.out.println("\n--- Doctor Section ---");
        System.out.println("1. Add Doctor");
        System.out.println("2. Admit Patient");
        System.out.println("3. Discharge Patient");
        System.out.println("4. List All Patients");
        System.out.print("Enter choice: ");
        int c = sc.nextInt();
        sc.nextLine();
        switch (c) {
            case 1 -> {
                System.out.print("Doctor name: ");
                String name = sc.nextLine();
                System.out.print("Specialization: ");
                String spec = sc.nextLine();
                doctorService.saveOrUpdateDoctor(new Doctor(name, spec));
                System.out.println("Doctor added!");
            }
            case 2 -> {
                System.out.print("Patient ID: ");
                int pid = sc.nextInt();
                System.out.print("Doctor ID: ");
                int did = sc.nextInt();
                sc.nextLine();
                Optional<Patient> patient = patientService.getPatientById(pid);
                Optional<Doctor> doctor = doctorService.getDoctorById(did);
                if (patient.isPresent() && doctor.isPresent()) {
                    Admission adm = admissionService.admitPatient(patient.get(), doctor.get());
                    System.out.println("Patient admitted: " + adm);
                } else {
                    System.out.println("Patient or Doctor not found.");
                }
            }
            case 3 -> {
                System.out.print("Admission ID to discharge: ");
                int aid = sc.nextInt();
                sc.nextLine();
                Admission adm = admissionService.dischargePatient(aid);
                System.out.println(adm != null ? "Patient discharged: " + adm : "Admission not found.");
            }
            case 4 -> patientService.getAllPatients().forEach(System.out::println);
            default -> System.out.println("Invalid choice.");
        }
    }

    private void patientMenu(Scanner sc) {
        System.out.println("\n--- Patient Section ---");
        System.out.println("1. Register Patient");
        System.out.println("2. List Doctors");
        System.out.print("Enter choice: ");
        int c = sc.nextInt();
        sc.nextLine();
        switch (c) {
            case 1 -> {
                System.out.print("Patient name: ");
                String name = sc.nextLine();
                System.out.print("Email: ");
                String email = sc.nextLine();
                patientService.registerPatient(new Patient(name, email));
                System.out.println("Patient registered!");
            }
            case 2 -> doctorService.getAllDoctors().forEach(System.out::println);
            default -> System.out.println("Invalid choice.");
        }
    }
}
