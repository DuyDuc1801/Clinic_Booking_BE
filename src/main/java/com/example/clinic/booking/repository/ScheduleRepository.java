package com.example.clinic.booking.repository;

import com.example.clinic.booking.entity.Schedule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface ScheduleRepository extends JpaRepository<Schedule, Long> {

    // Tìm kiếm tất cả lịch làm việc của một bác sĩ trong một khoảng ngày
    List<Schedule> findByDoctor_UserIdAndDateBetweenOrderByDateAscStartTimeAsc(Integer doctorId, LocalDate startDate, LocalDate endDate);

    // Tìm kiếm lịch làm việc của bác sĩ theo ngày cụ thể
    List<Schedule> findByDoctor_UserIdAndDate(Integer doctorId, LocalDate date);
}
