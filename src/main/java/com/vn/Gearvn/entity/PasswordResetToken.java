package com.vn.Gearvn.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;


@Entity
public class PasswordResetToken {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String token;

    @OneToOne
    private Users user;

    private LocalDateTime expiryDate;
}
