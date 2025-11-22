package com.example.clinic.booking.repository;

import com.example.clinic.booking.entity.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
// Khóa chính của Doctor là Integer (userId)
public interface DoctorRepository extends JpaRepository<Doctor, Integer> {

    // Tìm kiếm bác sĩ theo ID chuyên khoa
    List<Doctor> findBySpecialty_Id(Integer specialtyId);
}
