package com.example.clinic.booking.repository;

import com.example.clinic.booking.entity.Specialty;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SpecialtyRepository extends JpaRepository<Specialty, Integer> {
    // Không cần thêm phương thức tùy chỉnh nào, chỉ dùng các phương thức CRUD có sẵn.
}
