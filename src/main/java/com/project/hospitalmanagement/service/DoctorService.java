package com.project.hospitalmanagement.service;

import com.project.hospitalmanagement.model.Doctor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DoctorService {

    public DoctorService() {

    }

    public List<Doctor> getAllDoctors() {
        try {
            return null;
        } catch (Exception e) {
            System.out.println("Error message in getAllDoctors: " + e.getMessage());
            return null;
        }
    }

    public Doctor getDoctorById(long id) {
        try {
            return null;
        } catch (Exception e) {
            System.out.println("Error message in getDoctorById: " + e.getMessage());
            return null;
        }
    }

    public void setDoctor(Doctor doctor) {
        try {
            // save doctor
        } catch (Exception e) {
            System.out.println("Error message in setting Doctor: " + e.getMessage());
        }
    }

    public void updateDoctor(long id) {
        try {
            // update logic
        } catch (Exception e) {
            System.out.println("Error message in updateDoctor: " + e.getMessage());
        }
    }

    public void deleteDoctor(long id) {
        try {
            // delete logic
        } catch (Exception e) {
            System.out.println("Error message in deleting Doctor: " + e.getMessage());
        }
    }
}
