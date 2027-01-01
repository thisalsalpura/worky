package com.thisal.worky.dto.response;

import java.time.Instant;
import java.time.LocalDate;

public record UserResponse(
        String fname,
        String lname,
        String pronoun,
        String email,
        MobileResponse mobile,
        LocalDate dob,
        Instant createdAt,
        Instant updatedAt,
        boolean emailVerified,
        String status,
        AddressResponse address,
        String profileURL,
        String linkedinURL,
        String githubURL,
        String role
) {
}