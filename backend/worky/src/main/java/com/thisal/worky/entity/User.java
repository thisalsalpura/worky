package com.thisal.worky.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false, length = 50)
    private String fname;

    @Column(nullable = false, length = 50)
    private String lname;

    @Column(length = 20)
    private String pronoun;

    @Column(unique = true, nullable = false, updatable = false, length = 150)
    private String email;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "mobile_country_code_id", nullable = false)
    private Country mobileCountryCode;

    @Column(unique = true, nullable = false, length = 14)
    private String mobileNum;

    private LocalDate dob;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    @Column(nullable = false)
    private boolean isEmailVerified;

    @Column(nullable = false, length = 10)
    private String status;

    @Embedded
    private Address address;

    private String profileURL;

    private String linkedInURL;

    private String gitHubURL;

    @Column(nullable = false, length = 20)
    private String role;

    @PrePersist
    void onCreate() {
        createdAt = LocalDateTime.now();
    }

    @PreUpdate
    void onUpdate() {
        updatedAt = LocalDateTime.now();
    }

}