package com.project.hospitalmanagement.controller;

import com.project.hospitalmanagement.model.Doctor;
import com.project.hospitalmanagement.service.DoctorService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/doctor")
public class DoctorController {

    private final DoctorService doctorService;

    public DoctorController(DoctorService doctorService) {
        this.doctorService = doctorService;
    }

    @GetMapping
    public List<Doctor> getAllDoctor() {
        return doctorService.getAllDoctors();
    }

    @GetMapping("/{id}")
    public Doctor getDoctorById(@PathVariable long id) {
        return doctorService.getDoctorById(id);
    }

    @PostMapping
    public void setDoctor(@RequestBody Doctor doctor) {
        doctorService.setDoctor(doctor);
    }

    @PutMapping("/{id}")
    public void updateDoctor(@PathVariable long id) {
        doctorService.updateDoctor(id);
    }

    @DeleteMapping("/{id}")
    public void deleteDoctor(@PathVariable long id) {
        doctorService.deleteDoctor(id);
    }
}
