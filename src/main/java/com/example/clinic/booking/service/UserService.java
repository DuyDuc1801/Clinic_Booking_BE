package com.example.clinic.booking.service;

import com.example.clinic.booking.entity.User;
import java.util.Optional;

public interface UserService {
    // Tìm kiếm người dùng bằng email (dùng cho Đăng nhập)
    Optional<User> findUserByEmail(String email);

    // Kiểm tra xem email đã tồn tại trong hệ thống chưa (dùng cho Đăng ký)
    Boolean isEmailExist(String email);

    // Lưu người dùng mới (đăng ký)
    User saveUser(User user);
}
