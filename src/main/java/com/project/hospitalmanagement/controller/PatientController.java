package com.project.hospitalmanagement.controller;

import com.project.hospitalmanagement.model.Patient;
import com.project.hospitalmanagement.service.PatientService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/patient")
public class PatientController {

    private final PatientService patientService;

    public PatientController(PatientService patientService) {
        this.patientService = patientService;
    }

    @GetMapping
    public List<Patient> getAllPatients() {
        return patientService.getAllPatients();
    }

    @GetMapping("/{id}")
    public Patient getPatientById(@PathVariable long id) {
        return patientService.getPatientById(id);
    }

    @PostMapping
    public void setPatient(@RequestBody Patient patient) {
        patientService.setPatient(patient);
    }

    @PutMapping("/{id}")
    public void updatePatient(@PathVariable long id) {
        patientService.updatePatient(id);
    }

    @DeleteMapping("/{id}")
    public void deletePatient(@PathVariable long id) {
        patientService.deletePatient(id);
    }
}
