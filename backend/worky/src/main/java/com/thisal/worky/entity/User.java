package com.thisal.worky.entity;

import com.thisal.worky.enums.UserPronoun;
import com.thisal.worky.enums.UserRole;
import com.thisal.worky.enums.UserStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(
        name = "users",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uk_user_mobile",
                        columnNames = {"mobile_country_code_id", "mobile_num"}
                )
        }
)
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

    @Enumerated(EnumType.STRING)
    @Column(length = 20)
    private UserPronoun pronoun;

    @Column(unique = true, nullable = false, updatable = false, length = 150)
    private String email;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "mobile_country_code_id", nullable = false)
    private Country mobileCountryCode;

    @Column(name = "mobile_num", nullable = false, length = 14)
    private String mobileNum;

    private LocalDate dob;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    @Column(nullable = false)
    private boolean emailVerified;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private UserStatus status;

    @Embedded
    private Address address;

    @Column(length = 512)
    private String profileURL;

    @Column(length = 512)
    private String linkedInURL;

    @Column(length = 512)
    private String gitHubURL;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private UserRole role;

    @PrePersist
    void onCreate() {
        createdAt = LocalDateTime.now();
    }

    @PreUpdate
    void onUpdate() {
        updatedAt = LocalDateTime.now();
    }

}