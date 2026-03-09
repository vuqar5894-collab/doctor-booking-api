package com.vugar.doctorbooking.dto;

import lombok.Data;

@Data
public class CreateDoctorRequest {
    private Long userId;
    private String specialization;
    private Integer experienceYears;
    private String clinicAddress;
}