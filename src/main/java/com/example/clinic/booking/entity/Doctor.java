package com.example.clinic.booking.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import lombok.Data;

@Entity
@Table(name = "doctors")
@Data
public class Doctor {

    // Khóa chính và Khóa ngoại liên kết 1-1 với bảng users
    @Id
    @Column(name = "user_id")
    private Integer userId;

    // Quan hệ 1-1 với User (thông tin cơ bản)
    // MapsId("userId") cho phép dùng user_id làm Khóa chính
    @OneToOne
    @MapsId("userId")
    @JoinColumn(name = "user_id")
    private User user;

    // Quan hệ Many-to-One với Specialty
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "specialty_id")
    private Specialty specialty;

    @Column(name = "clinic_info", columnDefinition = "TEXT")
    private String clinicInfo;

    @Column(name = "price", precision = 10, scale = 2) // Chính xác (10 chữ số tổng cộng, 2 sau dấu phẩy)
    private BigDecimal price; // Thay đổi từ Double sang BigDecimal

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Specialty getSpecialty() {
        return specialty;
    }

    public void setSpecialty(Specialty specialty) {
        this.specialty = specialty;
    }

    public String getClinicInfo() {
        return clinicInfo;
    }

    public void setClinicInfo(String clinicInfo) {
        this.clinicInfo = clinicInfo;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }
}
