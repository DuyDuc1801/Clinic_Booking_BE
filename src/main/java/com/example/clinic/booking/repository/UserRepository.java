package com.example.clinic.booking.repository;

import com.example.clinic.booking.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Integer> {

    // 💡 Phương thức tìm kiếm: Tìm User theo email.
    // Tên phương thức phải tuân theo quy tắc đặt tên của Spring Data JPA.
    Optional<User> findByEmail(String email);

    // 💡 Phương thức kiểm tra: Kiểm tra xem email có tồn tại không.
    Boolean existsByEmail(String email);
}
