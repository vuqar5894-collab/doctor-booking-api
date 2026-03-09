package com.vugar.doctorbooking.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class CreateAppointmentRequest {

    private Long doctorId;
    private LocalDateTime appointmentTime;

}