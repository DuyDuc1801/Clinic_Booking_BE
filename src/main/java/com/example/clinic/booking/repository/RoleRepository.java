package com.example.clinic.booking.repository;

import com.example.clinic.booking.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
// Giao diện này thừa kế tất cả các phương thức CRUD cơ bản (save, findById, findAll, delete...)
// Tham số: <Tên Entity, Kiểu dữ liệu của Khóa Chính>
public interface RoleRepository extends JpaRepository<Role, Integer> {

    // Phương thức tùy chỉnh: Tìm Role theo tên
    Role findByRoleName(String roleName);
}
