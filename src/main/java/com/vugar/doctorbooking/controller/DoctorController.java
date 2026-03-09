package com.vugar.doctorbooking.controller;

import com.vugar.doctorbooking.dto.CreateDoctorRequest;
import com.vugar.doctorbooking.entity.Doctor;
import com.vugar.doctorbooking.service.DoctorService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/doctors")
@RequiredArgsConstructor
public class DoctorController {

    private final DoctorService doctorService;

    @PostMapping
    public Doctor createDoctor(@RequestBody CreateDoctorRequest request) {
        return doctorService.createDoctor(request);
    }

    @GetMapping
    public Page<Doctor> getDoctors(Pageable pageable){
        return doctorService.getDoctors(pageable);
    }

    @GetMapping("/{id}")
    public Doctor getDoctor(@PathVariable Long id) {
        return doctorService.getDoctor(id);
    }
    @GetMapping("/{id}/available-slots")
    public List<LocalDateTime> availableSlots(
            @PathVariable Long id,
            @RequestParam String date
    ) {

        LocalDate localDate = LocalDate.parse(date);

        return doctorService.getAvailableSlots(id, localDate);
    }
}