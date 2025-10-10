package com.ql.base_java_mobile.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name = "otps")
public class Otp {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String otpCode;

    @OneToOne
    @JoinColumn(name = "contact_id")
    private Contact contact;

    @CreationTimestamp
    private LocalDateTime createdAt;

}
