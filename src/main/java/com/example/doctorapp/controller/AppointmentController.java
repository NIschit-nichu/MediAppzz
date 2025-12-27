package com.example.doctorapp.controller;

import com.example.doctorapp.dto.AppointmentRequest;
import com.example.doctorapp.entity.Appointment;
import com.example.doctorapp.entity.Doctor;
import com.example.doctorapp.entity.User;
import com.example.doctorapp.service.AppointmentService;
import com.example.doctorapp.service.DoctorService;
import com.example.doctorapp.service.MailService;
import com.example.doctorapp.service.UserService;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/appointments")
public class AppointmentController {

    private final AppointmentService appointmentService;
    private final UserService userService;
    private final DoctorService doctorService;
    private final MailService mailService;

    public AppointmentController(AppointmentService appointmentService,
                                 UserService userService,
                                 DoctorService doctorService,
                                 MailService mailService) {
        this.appointmentService = appointmentService;
        this.userService = userService;
        this.doctorService = doctorService;
        this.mailService = mailService;
    }

    @GetMapping("/doctor/{id}")
    public String viewDoctor(@PathVariable Long id, Model model) {
        Doctor doctor = doctorService.getById(id);
        model.addAttribute("doctor", doctor);
        model.addAttribute("appointmentRequest", new AppointmentRequest());
        return "user/doctor-profile";  // create this template
    }

    @PostMapping("/book")
    public String bookAppointment(@ModelAttribute AppointmentRequest request,
                                  OAuth2AuthenticationToken authToken,
                                  Model model) {

        User user = userService.getOrCreateFromOAuth2(authToken);
        Appointment appt = appointmentService.bookAppointment(user, request);

        // Email notification to admin
        mailService.sendNewAppointmentToAdmin(appt);

        model.addAttribute("message",
                "Your appointment request has been submitted. You will be informed soon.");
        model.addAttribute("appointmentId", appt.getId());

        return "user/booking-success"; // small success page or you can redirect to dashboard
    }
}
