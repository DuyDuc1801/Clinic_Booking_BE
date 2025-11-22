package com.example.clinic.booking.service;

import com.example.clinic.booking.entity.Appointment;
import com.example.clinic.booking.entity.Schedule;
import com.example.clinic.booking.repository.AppointmentRepository;
import com.example.clinic.booking.repository.ScheduleRepository;
import com.example.clinic.booking.service.AppointmentService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
public class AppointmentServiceImpl implements AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final ScheduleRepository scheduleRepository;

    public AppointmentServiceImpl(AppointmentRepository appointmentRepository, ScheduleRepository scheduleRepository) {
        this.appointmentRepository = appointmentRepository;
        this.scheduleRepository = scheduleRepository;
    }

    @Override
    public List<Schedule> getAvailableSchedules(Integer doctorId, String dateString) {
        LocalDate date = LocalDate.parse(dateString);
        return scheduleRepository.findByDoctor_UserIdAndDate(doctorId, date);
    }

    @Override
    @Transactional
    public Appointment createAppointment(Appointment appointment) {
        Schedule schedule = appointment.getSchedule();

        // 1. Kiểm tra slot còn trống không
        if (schedule.getCurrentBookings() >= schedule.getMaxBookings()) {
            throw new RuntimeException("Slot khám đã đầy. Vui lòng chọn giờ khác.");
        }

        // 2. Tăng số lượng đặt lịch hiện tại và lưu lại Schedule
        schedule.setCurrentBookings(schedule.getCurrentBookings() + 1);
        scheduleRepository.save(schedule); // Cập nhật số lượng đặt

        // 3. Đặt trạng thái ban đầu và lưu lịch hẹn
        appointment.setStatus("PENDING");
        return appointmentRepository.save(appointment);
    }

    @Override
    public Appointment updateAppointmentStatus(Long appointmentId, String newStatus) {
        // ... (Logic tìm kiếm lịch hẹn và cập nhật trạng thái)
        // Đây là nơi Admin/Doctor sẽ dùng để xác nhận hoặc hủy lịch hẹn.
        // Cần thêm logic xử lý việc giảm current_bookings nếu lịch bị CANCELED

        Appointment appointment = appointmentRepository.findById(appointmentId)
                .orElseThrow(() -> new RuntimeException("Appointment not found."));

        appointment.setStatus(newStatus);
        return appointmentRepository.save(appointment);
    }

    @Override
    public List<Appointment> getPatientAppointments(Integer patientId) {
        return appointmentRepository.findByPatient_Id(patientId);
    }
}