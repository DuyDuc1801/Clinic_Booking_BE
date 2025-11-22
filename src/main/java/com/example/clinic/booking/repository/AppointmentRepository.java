package com.example.clinic.booking.repository;

import com.example.clinic.booking.entity.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AppointmentRepository extends JpaRepository<Appointment, Long> {

    // Tìm kiếm tất cả lịch hẹn theo ID của bệnh nhân
    List<Appointment> findByPatient_Id(Integer patientId);

    // Tìm kiếm tất cả lịch hẹn theo ID của bác sĩ (thông qua Schedule)
    List<Appointment> findBySchedule_Doctor_UserId(Integer doctorId);
}
