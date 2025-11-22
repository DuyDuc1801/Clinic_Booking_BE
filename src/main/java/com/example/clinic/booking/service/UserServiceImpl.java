package com.example.clinic.booking.service;

import com.example.clinic.booking.entity.Role;
import com.example.clinic.booking.entity.User;
import com.example.clinic.booking.repository.RoleRepository;
import com.example.clinic.booking.repository.UserRepository;
import com.example.clinic.booking.service.UserService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service // Đánh dấu đây là một Service Component
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    // Private final: Tự động inject qua constructor (Dependency Injection)

    // Constructor Injection
    public UserServiceImpl(UserRepository userRepository, RoleRepository roleRepository) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
    }

    @Override
    public Optional<User> findUserByEmail(String email) {
        return userRepository.findByEmail(email);
    }

    @Override
    public Boolean isEmailExist(String email) {
        return userRepository.existsByEmail(email);
    }

    @Override
    @Transactional // Đảm bảo toàn bộ thao tác được thực hiện trong một giao dịch
    public User saveUser(User user) {
        // 1. Tìm vai trò PATIENT mặc định
        Role patientRole = roleRepository.findByRoleName("PATIENT");
        if (patientRole == null) {
            // Xử lý lỗi nếu vai trò không tìm thấy
            throw new RuntimeException("Default role PATIENT not found.");
        }

        // 2. Thiết lập vai trò cho người dùng
        user.setRole(patientRole);

        // 3. (LƯU Ý QUAN TRỌNG): Mật khẩu thực tế phải được mã hóa tại đây!
        // user.setPassword(passwordEncoder.encode(user.getPassword()));

        // 4. Lưu User vào CSDL
        return userRepository.save(user);
    }
}