package com.thisal.worky.dto.response;

public record UserResponse(
        String fname,
        String lname,
        String pronoun,
        String email,
        String mobile,
        String dob,
        String createdAt,
        String updatedAt,
        boolean emailVerified,
        String status,
        String address,
        String profileURL,
        String linkedinURL,
        String githubURL,
        String role
) {
}