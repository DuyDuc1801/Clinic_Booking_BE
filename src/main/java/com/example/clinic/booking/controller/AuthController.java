package com.example.clinic.booking.controller;

import com.example.clinic.booking.entity.User;
import com.example.clinic.booking.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController // Đánh dấu đây là Controller xử lý API REST
@RequestMapping("/api/auth") // Tất cả API trong lớp này sẽ bắt đầu bằng /api/auth
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    // API ĐĂNG KÝ (POST: /api/auth/register)
    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@RequestBody User user) {
        // Kiểm tra email đã tồn tại
        if (userService.isEmailExist(user.getEmail())) {
            return new ResponseEntity<>("Email đã được sử dụng!", HttpStatus.BAD_REQUEST);
        }

        // Tạo người dùng mới (Service sẽ gán Role PATIENT mặc định)
        User newUser = userService.saveUser(user);

        // Trả về phản hồi thành công (Không nên trả về mật khẩu)
        return new ResponseEntity<>("Đăng ký thành công! User ID: " + newUser.getId(), HttpStatus.CREATED);
    }

    // API ĐĂNG NHẬP (LƯU Ý: Đây là ví dụ RẤT ĐƠN GIẢN, cần Spring Security cho bảo mật)
    @PostMapping("/login")
    public ResponseEntity<?> authenticateUser(@RequestBody User loginUser) {
        // Trong thực tế, bạn phải dùng Spring Security để so sánh mật khẩu mã hóa
        return userService.findUserByEmail(loginUser.getEmail())
                .filter(user -> user.getPassword().equals(loginUser.getPassword())) // Kiểm tra mật khẩu (chỉ ví dụ)
                .map(user -> new ResponseEntity<>("Đăng nhập thành công!", HttpStatus.OK))
                .orElseGet(() -> new ResponseEntity<>("Sai email hoặc mật khẩu!", HttpStatus.UNAUTHORIZED));
    }
}
