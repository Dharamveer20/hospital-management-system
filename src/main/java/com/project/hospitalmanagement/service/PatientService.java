package com.project.hospitalmanagement.service;

import com.project.hospitalmanagement.model.Patient;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PatientService {

    public PatientService() {

    }

    public List<Patient> getAllPatients() {
        try {
            return null;
        } catch (Exception e) {
            System.out.println("Error message in getAllPatients: " + e.getMessage());
            return null;
        }
    }

    public Patient getPatientById(long id) {
        try {
            return null;
        } catch (Exception e) {
            System.out.println("Error message in getPatientById: " + e.getMessage());
            return null;
        }
    }

    public void setPatient(Patient patient) {
        try {
            // save patient
        } catch (Exception e) {
            System.out.println("Error message in setting Patient: " + e.getMessage());
        }
    }

    public void updatePatient(long id) {
        try {
            // update logic
        } catch (Exception e) {
            System.out.println("Error message in updatePatient: " + e.getMessage());
        }
    }

    public void deletePatient(long id) {
        try {
            // delete logic
        } catch (Exception e) {
            System.out.println("Error message in deleting Patient: " + e.getMessage());
        }
    }
}
