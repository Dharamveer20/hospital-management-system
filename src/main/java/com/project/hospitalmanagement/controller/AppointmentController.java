package com.project.hospitalmanagement.controller;

import com.project.hospitalmanagement.model.Appointment;
import com.project.hospitalmanagement.service.AppointmentService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/appointment")
public class AppointmentController {

    private static final Logger logger = LoggerFactory.getLogger(AppointmentController.class);

//    @Autowired
    AppointmentService appointmentService;

    public AppointmentController(AppointmentService appointmentService){
        this.appointmentService = appointmentService;
    }

    @GetMapping
//    @ResponseBody
    public Page<Appointment> getAllAppointment(@RequestParam (defaultValue = "0") int page, @RequestParam (defaultValue = "2") int size){
        System.out.println("Get ALl appointment");
        logger.info("Get ALl appointment");

        Page<Appointment> allAppointments = appointmentService.getAllAppointment(page,size);
        return allAppointments;

//        return new ArrayList<Appointment>();
//        return "Helo";
    }

    @GetMapping("/{id}")
    public Optional<Appointment> getAppointmentById(@PathVariable long id){
        logger.info("Appointment with id {}", id );
        System.out.println("Appointment with id: " + id);

        Optional<Appointment> appointment = appointmentService.getAppointmentById(id);
        return appointment;

    }

    @PostMapping
    public Appointment postAppointment(@RequestBody Appointment appointment ){
        logger.info("Post patient called");
        System.out.println("Post patient called");

        return appointmentService.setAppointment(appointment);

    }

    @PutMapping("/{id}")
    public void updateAppointmentById( @PathVariable Long id, @RequestBody Appointment appointment){
        System.out.println("Update patient with id: " + id);

        appointmentService.updateAppointment(id, appointment);
    }

    @DeleteMapping("/{id}")
    public void deleteAppointmentById(@PathVariable Long id){

        System.out.println("Update patient with id: " + id);
        appointmentService.deleteAppointmentById(id);

    }
}
