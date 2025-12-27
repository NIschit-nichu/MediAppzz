package com.example.doctorapp.controller;

import com.example.doctorapp.entity.Appointment;
import com.example.doctorapp.entity.Doctor;
import com.example.doctorapp.entity.User;
import com.example.doctorapp.service.AppointmentService;
import com.example.doctorapp.service.DoctorService;
import com.example.doctorapp.service.UserService;
import com.example.doctorapp.service.ChatbotService;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class UserController {

    private final UserService userService;
    private final DoctorService doctorService;
    private final AppointmentService appointmentService;
    private final ChatbotService chatbotService;

    public UserController(UserService userService,
                          DoctorService doctorService,
                          AppointmentService appointmentService,
                          ChatbotService chatbotService) {
        this.userService = userService;
        this.doctorService = doctorService;
        this.appointmentService = appointmentService;
        this.chatbotService = chatbotService;
    }

    // helper to avoid repeating code
    private void loadDashboardData(User user, Model model) {
        List<Doctor> doctors = doctorService.findAll();
        List<Appointment> history = appointmentService.getUserAppointments(user);

        model.addAttribute("user", user);
        model.addAttribute("doctors", doctors);
        model.addAttribute("appointments", history);
    }

    @GetMapping("/user/dashboard")
    public String dashboard(OAuth2AuthenticationToken authToken, Model model) {
        User user = userService.getOrCreateFromOAuth2(authToken);
        loadDashboardData(user, model);
        return "user/dashboard";   // templates/user/dashboard.html
    }

    @PostMapping("/chat")
    public String chat(@RequestParam("message") String message,
                       OAuth2AuthenticationToken authToken,
                       Model model) {

        // ensure we still know who the user is
        User user = userService.getOrCreateFromOAuth2(authToken);

        // call OpenAI chatbot
        String reply = chatbotService.ask(message);

        // reload normal dashboard data
        loadDashboardData(user, model);

        // add chatbot data
        model.addAttribute("userMessage", message);
        model.addAttribute("botReply", reply);

        // return same dashboard view
        return "user/dashboard";
    }
}
