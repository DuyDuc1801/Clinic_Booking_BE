package com.example.clinic.booking.service;

import com.example.clinic.booking.entity.Appointment;
import com.example.clinic.booking.entity.Schedule;
import java.util.List;
import java.util.Optional;

public interface AppointmentService {

    // Tìm kiếm tất cả lịch làm việc của một bác sĩ theo ngày (dùng để hiển thị slot trống)
    List<Schedule> getAvailableSchedules(Integer doctorId, String date);

    // Bệnh nhân đặt lịch
    Appointment createAppointment(Appointment appointment);

    // Cập nhật trạng thái lịch hẹn (Ví dụ: từ PENDING sang CONFIRMED)
    Appointment updateAppointmentStatus(Long appointmentId, String newStatus);

    // Lấy lịch sử đặt lịch của bệnh nhân
    List<Appointment> getPatientAppointments(Integer patientId);
}