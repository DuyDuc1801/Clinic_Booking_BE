package com.example.clinic.booking.controller;

import com.example.clinic.booking.entity.Appointment;
import com.example.clinic.booking.entity.Schedule;
import com.example.clinic.booking.service.AppointmentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/appointments")
public class AppointmentController {

    private final AppointmentService appointmentService;

    public AppointmentController(AppointmentService appointmentService) {
        this.appointmentService = appointmentService;
    }

    // API 1: TÌM KIẾM SLOT TRỐNG THEO BÁC SĨ VÀ NGÀY
    // GET: /api/appointments/schedules?doctorId=2&date=2025-11-21
    @GetMapping("/schedules")
    public ResponseEntity<List<Schedule>> getAvailableSchedules(
            @RequestParam Integer doctorId,
            @RequestParam String date) {

        List<Schedule> schedules = appointmentService.getAvailableSchedules(doctorId, date);
        return ResponseEntity.ok(schedules);
    }

    // API 2: ĐẶT LỊCH HẸN
    // POST: /api/appointments/book
    @PostMapping("/book")
    public ResponseEntity<?> bookAppointment(@RequestBody Appointment appointment) {
        try {
            Appointment newAppointment = appointmentService.createAppointment(appointment);
            return new ResponseEntity<>(newAppointment, HttpStatus.CREATED);
        } catch (RuntimeException e) {
            // Trả về lỗi nếu slot đã đầy
            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }

    // API 3: XEM LỊCH SỬ ĐẶT LỊCH CỦA BỆNH NHÂN
    // GET: /api/appointments/patient/3
    @GetMapping("/patient/{patientId}")
    public ResponseEntity<List<Appointment>> getPatientAppointments(@PathVariable Integer patientId) {
        List<Appointment> appointments = appointmentService.getPatientAppointments(patientId);
        return ResponseEntity.ok(appointments);
    }

    // API 4: CẬP NHẬT TRẠNG THÁI LỊCH HẸN (Dành cho Admin/Doctor)
    // PUT: /api/appointments/1/status?newStatus=CONFIRMED
    @PutMapping("/{appointmentId}/status")
    public ResponseEntity<?> updateStatus(@PathVariable Long appointmentId, @RequestParam String newStatus) {
        try {
            Appointment updatedAppointment = appointmentService.updateAppointmentStatus(appointmentId, newStatus);
            return ResponseEntity.ok(updatedAppointment);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }
}
