package com.example.doctorapp.controller;

import com.example.doctorapp.entity.Appointment;
import com.example.doctorapp.service.AppointmentService;
import com.example.doctorapp.service.MailService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final AppointmentService appointmentService;
    private final MailService mailService;

    public AdminController(AppointmentService appointmentService,
                           MailService mailService) {
        this.appointmentService = appointmentService;
        this.mailService = mailService;
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        List<Appointment> appointments = appointmentService.getAllAppointments();
        model.addAttribute("appointments", appointments);
        return "admin/dashboard";     // templates/admin/dashboard.html
    }

    @PostMapping("/appointments/{id}/arrange")
    public String arrange(@PathVariable Long id) {
        Appointment appt = appointmentService.markArranged(id);

        // Email doctor + user
        mailService.sendAppointmentArrangedToDoctor(appt);
        mailService.sendAppointmentArrangedToUser(appt);

        return "redirect:/admin/dashboard";
    }
}
