package com.example.doctorapp.service;

import com.example.doctorapp.dto.AppointmentRequest;
import com.example.doctorapp.entity.Appointment;
import com.example.doctorapp.entity.Doctor;
import com.example.doctorapp.entity.User;
import com.example.doctorapp.repository.AppointmentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final DoctorService doctorService;

    public AppointmentService(AppointmentRepository appointmentRepository,
                              DoctorService doctorService) {
        this.appointmentRepository = appointmentRepository;
        this.doctorService = doctorService;
    }

    public Appointment bookAppointment(User user, AppointmentRequest request) {
        Doctor doctor = doctorService.getById(request.getDoctorId());

        Appointment appointment = new Appointment(
                user,
                doctor,
                request.getPatientName(),
                request.getPatientAge(),
                request.getProblemDescription(),
                request.getSeverity()
        );

        return appointmentRepository.save(appointment);
    }

    public List<Appointment> getUserAppointments(User user) {
        return appointmentRepository.findByUser(user);
    }

    public List<Appointment> getAllAppointments() {
        return appointmentRepository.findAll();
    }

    public Appointment markArranged(Long id) {
        Appointment appt = appointmentRepository.findById(id).orElseThrow();
        appt.setStatus("ARRANGED");
        return appointmentRepository.save(appt);
    }
}
