package com.vugar.doctorbooking.service;

import com.vugar.doctorbooking.dto.CreateDoctorRequest;
import com.vugar.doctorbooking.entity.Appointment;
import com.vugar.doctorbooking.entity.Doctor;
import com.vugar.doctorbooking.entity.User;
import com.vugar.doctorbooking.repository.AppointmentRepository;
import com.vugar.doctorbooking.repository.DoctorRepository;
import com.vugar.doctorbooking.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class DoctorService {

    private final DoctorRepository doctorRepository;
    private final UserRepository userRepository;
    private final AppointmentRepository appointmentRepository;

    public Doctor createDoctor(CreateDoctorRequest request) {

        User user = userRepository.findById(request.getUserId())
                .orElseThrow();

        Doctor doctor = Doctor.builder()
                .user(user)
                .specialization(request.getSpecialization())
                .experienceYears(request.getExperienceYears())
                .clinicAddress(request.getClinicAddress())
                .build();

        return doctorRepository.save(doctor);
    }

    public Page<Doctor> getDoctors(Pageable pageable){
        return doctorRepository.findAll(pageable);
    }

    public Doctor getDoctor(Long id) {
        return doctorRepository.findById(id)
                .orElseThrow();
    }
    public List<LocalDateTime> getAvailableSlots(Long doctorId, LocalDate date) {

        LocalDateTime start = date.atTime(9,0);
        LocalDateTime end = date.atTime(17,0);

        List<Appointment> appointments =
                appointmentRepository.findByDoctorIdAndAppointmentTimeBetween(
                        doctorId,
                        start,
                        end
                );

        List<LocalDateTime> booked =
                appointments.stream()
                        .map(Appointment::getAppointmentTime)
                        .toList();

        List<LocalDateTime> available = new ArrayList<>();

        LocalDateTime current = start;

        while(current.isBefore(end)){

            if(!booked.contains(current)){
                available.add(current);
            }

            current = current.plusHours(1);
        }

        return available;
    }

}
