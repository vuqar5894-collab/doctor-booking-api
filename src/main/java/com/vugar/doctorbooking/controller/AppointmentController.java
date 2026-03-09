package com.vugar.doctorbooking.controller;

import com.vugar.doctorbooking.dto.AppointmentResponse;
import com.vugar.doctorbooking.dto.CreateAppointmentRequest;
import com.vugar.doctorbooking.entity.Appointment;
import com.vugar.doctorbooking.service.AppointmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/appointments")
@RequiredArgsConstructor
public class AppointmentController {

    private final AppointmentService appointmentService;

    @PostMapping
    public AppointmentResponse create(
            @RequestBody CreateAppointmentRequest request,
            Authentication authentication
    ){

        String email = authentication.getName();

        Appointment appointment =
                appointmentService.createAppointment(request,email);

        return appointmentService.map(appointment);
    }
    @GetMapping("/patient/{patientId}")
    public List<Appointment> patientAppointments(@PathVariable Long patientId) {
        return appointmentService.getPatientAppointments(patientId);
    }

    @GetMapping("/doctor/{doctorId}")
    public List<Appointment> doctorAppointments(@PathVariable Long doctorId) {
        return appointmentService.getDoctorAppointments(doctorId);
    }

    @PutMapping("/{id}/cancel")
    public void cancel(@PathVariable Long id) {
        appointmentService.cancelAppointment(id);
    }
}