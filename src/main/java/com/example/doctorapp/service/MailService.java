package com.example.doctorapp.service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.ThreadLocalRandom;

import com.example.doctorapp.entity.Appointment;
import com.example.doctorapp.entity.Doctor;
import com.example.doctorapp.entity.User;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class MailService {

    private final JavaMailSender mailSender;

    // Email that receives new appointment notifications
    @Value("${mail.admin.to:your.email@gmail.com}")  // TODO: put your admin email in application.properties
    private String adminNotificationEmail;

    public MailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    // ---------- HELPER: generate time between 10:00 AM and 10:00 PM ----------

    /**
     * Generates a random time today between 10:00 AM and 10:00 PM
     * and returns it as a formatted string, e.g. "08 Dec 2025, 03:45 PM".
     */
    private String generateAppointmentTime() {
        // Allowed time window
        LocalTime start = LocalTime.of(10, 0);  // 10:00 AM
        LocalTime end   = LocalTime.of(22, 0);  // 10:00 PM

        // Convert to minutes
        int startMinutes = start.getHour() * 60 + start.getMinute();
        int endMinutes   = end.getHour() * 60 + end.getMinute();

        // Pick a random minute in that range
        int randomMinute = ThreadLocalRandom.current()
                .nextInt(startMinutes, endMinutes + 1);

        // Convert back to LocalTime
        LocalTime randomTime = LocalTime.of(
                randomMinute / 60,
                randomMinute % 60
        );

        // Combine with today's date
        LocalDateTime scheduledDateTime = LocalDate.now().atTime(randomTime);

        // Format nicely for email
        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd MMM yyyy, hh:mm a");

        return scheduledDateTime.format(formatter);
    }

    // ---------- GENERIC SEND ----------

    private void send(String to, String subject, String body) {
        SimpleMailMessage msg = new SimpleMailMessage();
        msg.setTo(to);
        msg.setSubject(subject);
        msg.setText(body);
        mailSender.send(msg);
    }

    // ---------- EMAIL: NEW APPOINTMENT TO ADMIN ----------

    public void sendNewAppointmentToAdmin(Appointment appt) {
        String subject = "New appointment request - " + appt.getDoctor().getSpecialization();
        String body = """
                New appointment request:

                User: %s (%s)
                Patient: %s, age %d
                Doctor: %s (%s)
                Severity: %s
                Status: %s
                Problem:
                %s
                """.formatted(
                appt.getUser().getName(), appt.getUser().getEmail(),
                appt.getPatientName(), appt.getPatientAge(),
                appt.getDoctor().getName(), appt.getDoctor().getSpecialization(),
                appt.getSeverity(), appt.getStatus(),
                appt.getProblemDescription()
        );

        send(adminNotificationEmail, subject, body);
    }

    // ---------- EMAIL: ARRANGED → DOCTOR ----------

    public void sendAppointmentArrangedToDoctor(Appointment appt) {
        Doctor d = appt.getDoctor();

        // Generate a time between 10 AM and 10 PM
        String scheduledTime = generateAppointmentTime();

        String subject = "Appointment arranged - " + d.getName();
        String body = """
                Dear %s,

                You have a new appointment arranged:

                Patient: %s, age %d
                Severity: %s
                Scheduled Time: %s

                Problem:
                %s

                Please reply to the admin with your proposed time / meeting link
                if this time does not work for you.

                Regards,
                Admin
                """.formatted(
                d.getName(),
                appt.getPatientName(), appt.getPatientAge(),
                appt.getSeverity(),
                scheduledTime,
                appt.getProblemDescription()
        );

        // TODO: ensure doctor.email is a valid address
        if (d.getEmail() != null) {
            send(d.getEmail(), subject, body);
        }
    }

    // ---------- EMAIL: ARRANGED → USER ----------

    public void sendAppointmentArrangedToUser(Appointment appt) {
        User u = appt.getUser();

        // Generate a time between 10 AM and 10 PM
        String scheduledTime = generateAppointmentTime();

        String subject = "Your appointment has been arranged";
        String body = """
                Hi %s,

                Your appointment request with %s (%s) has been marked as ARRANGED by the admin.

                Scheduled Time:
                %s

                Please be available around this time.
                You will be informed if there are any changes.

                Thank you,
                Doctor Assist
                """.formatted(
                u.getName(),
                appt.getDoctor().getName(), appt.getDoctor().getSpecialization(),
                scheduledTime
        );

        send(u.getEmail(), subject, body);
    }
}
