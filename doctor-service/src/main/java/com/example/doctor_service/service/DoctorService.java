package com.example.doctor_service.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.doctor_service.exceptions.InvalidInputException;
import com.example.doctor_service.exceptions.UserNotFoundException;
import com.example.doctor_service.model.Doctor;
import com.example.doctor_service.repository.DoctorRepository;


@Service 
public class DoctorService {

    DoctorRepository doctorRepository;

    public DoctorService(DoctorRepository doctorRepository) {
        this.doctorRepository = doctorRepository;
    }


    public Doctor addDoctor(Doctor doctor) {
        if (doctor == null) throw new InvalidInputException("Doctor object is null");
        doctorRepository.save(doctor);
        return doctor;
    }

    public List<Doctor> getAllDoctors(){
        return doctorRepository.findAll();
    }

    public Doctor getDoctorById(Integer doctorId){
        return doctorRepository.findById(doctorId).orElseThrow(() -> new UserNotFoundException("Doctor with id "+doctorId + " not found."));
    }

    // public Doctor updateDoctor(Doctor doctor){/
    //     Doctor doctor = doctorRepository.findById(doctor.getDoctorId()).orElseThrow(() -> new UserNotFoundException("Doctor with id "+doctor.getDoctorId() + " not found."));

    //     return doctorRepository.update
    // }

    public Doctor deleteDoctorById(Integer doctorId){
        Doctor doctor = doctorRepository.findById(doctorId).orElseThrow(() -> new UserNotFoundException("Doctor with id "+doctorId + " not found."));
        doctorRepository.deleteById(doctorId);
        return doctor;
    }

}