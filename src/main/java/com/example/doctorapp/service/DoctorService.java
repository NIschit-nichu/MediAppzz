package com.example.doctorapp.service;

import com.example.doctorapp.entity.Doctor;
import com.example.doctorapp.repository.DoctorRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DoctorService {

    private final DoctorRepository doctorRepository;

    public DoctorService(DoctorRepository doctorRepository) {
        this.doctorRepository = doctorRepository;
    }

    @PostConstruct
    public void initSampleDoctors() {
    	if(doctorRepository.count()==0) {
            doctorRepository.save(new Doctor(
                    "Dr. Aarya Verma",
                    "Cardiologist",
                    4.8,
                    "/images/doctors/cardio1.jpg",
                    "Expert in cardiac imaging and preventive cardiology.",
                    "cardio@example.com"       // TODO: replace with real doctor email
            ));
            doctorRepository.save(new Doctor(
                    "Dr. Karan Rao",
                    "Dermatologist",
                    4.6,
                    "/images/doctors/derma1.webp",
                    "Specialist in acne, pigmentation, and cosmetic dermatology.",
                    "derma@example.com"
            ));
            doctorRepository.save(new Doctor(
                    "Dr. Neha Sinha",
                    "Neurologist",
                    4.9,
                    "/images/doctors/neuro1.webp",
                    "Focus on migraine, epilepsy, and neuro-immunology.",
                    "neuro@example.com"
            ));
            doctorRepository.save(new Doctor(
            		"Dr. Neha Reddy",
            		"Physiotherapy",
            		4.7,
            		"/images/doctors/physiothe.jpg",
            		"focusing on the treatment of injuries, disabilities, and disorders through physical methods.",
            		"nehareddy891@example.com"
            		));
            doctorRepository.save(new Doctor(
            		"Dr. Shiva",
            		" audiologist",
            		4.0,
            		"/images/doctors/aud.jpg",
            		"Focus on treating inner ear disorders, like benign paroxysmal positional vertigo that can cause balance and/or hearing loss.",
            		"audiologist@example.com"
            		));
            doctorRepository.save(new Doctor(
            		"Dr. Sharma",
            		"General Surgeon",
            		4.2,
            		"/images/doctors/gs.jpg",
            		"Focus on the abdomen, digestive tract, skin, and other areas, addressing conditions such as appendicitis, hernias, and trauma.",
            		"neuro@example.com"
            		));
        }
    }
    public List<Doctor> findAll() {
        return doctorRepository.findAll();
    }

    public Doctor getById(Long id) {
        return doctorRepository.findById(id).orElseThrow();
    }
}
