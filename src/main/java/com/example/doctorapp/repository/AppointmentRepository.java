package com.example.doctorapp.repository;

import com.example.doctorapp.entity.Appointment;
import com.example.doctorapp.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {

    List<Appointment> findByUser(User user);
}
