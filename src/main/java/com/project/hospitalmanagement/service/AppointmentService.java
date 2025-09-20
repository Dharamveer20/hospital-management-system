package com.project.hospitalmanagement.service;

import com.project.hospitalmanagement.model.Appointment;
import com.project.hospitalmanagement.repository.AppointmentRepository;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;


import java.util.List;
import java.util.Optional;

@Service
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;

    AppointmentService(AppointmentRepository appointmentRepository){
        this.appointmentRepository = appointmentRepository;
    }

    public Page<Appointment> getAllAppointment(int page, int size) {
        try {
            Pageable pageable = PageRequest.of(page, size);
            return appointmentRepository.findAll(pageable);
        } catch (Exception e) {
            System.out.println("Error message in getAllAppointment: " + e.getMessage());
            return null;
        }
    }


    public Optional<Appointment> getAppointmentById(Long id) {
        try{
            return appointmentRepository.findById(id);
        }catch(Exception e){
            System.out.println("Error message in getAllAppointment: " + e.getMessage());
            return Optional.empty();
        }
    }

    public Appointment setAppointment(Appointment appointment) {
        try{
            appointmentRepository.save(appointment);
            return appointment;
        }catch(Exception e){
            System.out.println("Error message in setting appointment: " + e.getMessage());
            return null;
        }
    }

    public void updateAppointment(Long id, Appointment updatedAppointment) {
            Optional<Appointment> optionalAppointment = getAppointmentById(id);

            if (optionalAppointment.isPresent()) {
                Appointment currentAppointment = optionalAppointment.get();
                currentAppointment.setDate(updatedAppointment.getDate());
                currentAppointment.setDoctorId(updatedAppointment.getDoctorId());
                currentAppointment.setPatientId(updatedAppointment.getPatientId());

                appointmentRepository.save(currentAppointment);
//                return "Appointment updated successfully";
            } else {
                System.out.println("Unable to update appointment");
//                return "Appointment not found";
            }
    }

    public void deleteAppointmentById(Long id) {
        try{
            if(appointmentRepository.existsById(id))
                appointmentRepository.deleteById(id);
            else
                System.out.println("Can't delete appoint doesnt exist");
        }catch(Exception e){
            System.out.println("Error message in deleting Appoint : " + e.getMessage());
        }
    }
}
