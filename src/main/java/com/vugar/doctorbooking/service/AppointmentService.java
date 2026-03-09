package com.vugar.doctorbooking.service;

import com.vugar.doctorbooking.dto.AppointmentResponse;
import com.vugar.doctorbooking.dto.CreateAppointmentRequest;
import com.vugar.doctorbooking.entity.*;
import com.vugar.doctorbooking.exception.ApiException;
import com.vugar.doctorbooking.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final DoctorRepository doctorRepository;
    private final UserRepository userRepository;

    public Appointment createAppointment(CreateAppointmentRequest request, String email) {

        Doctor doctor = doctorRepository.findById(request.getDoctorId())
                .orElseThrow();

        User patient = userRepository.findByEmail(email)
                .orElseThrow();

        appointmentRepository
                .findByDoctorIdAndAppointmentTime(
                        request.getDoctorId(),
                        request.getAppointmentTime()
                )
                .ifPresent(a -> {
                    throw new ApiException("Slot already booked");
                });

        Appointment appointment = Appointment.builder()
                .doctor(doctor)
                .patient(patient)
                .appointmentTime(request.getAppointmentTime())
                .status(AppointmentStatus.BOOKED)
                .build();

        return appointmentRepository.save(appointment);
    }
    public List<Appointment> getPatientAppointments(Long patientId) {
        return appointmentRepository.findByPatientId(patientId);
    }

    public List<Appointment> getDoctorAppointments(Long doctorId) {
        return appointmentRepository.findByDoctorId(doctorId);
    }

    public void cancelAppointment(Long appointmentId) {

        Appointment appointment = appointmentRepository.findById(appointmentId)
                .orElseThrow();

        appointment.setStatus(AppointmentStatus.CANCELLED);

        appointmentRepository.save(appointment);
    }
    public AppointmentResponse map(Appointment appointment){

        return AppointmentResponse.builder()
                .id(appointment.getId())
                .doctorId(appointment.getDoctor().getId())
                .patientId(appointment.getPatient().getId())
                .appointmentTime(appointment.getAppointmentTime())
                .status(appointment.getStatus().name())
                .build();
    }
}