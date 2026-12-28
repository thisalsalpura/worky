package com.thisal.worky.dto.request;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;

public record CreateUserRequest(

        @NotBlank
        @Size(max = 50)
        String fname,

        @NotBlank
        @Size(max = 50)
        String lname,

        @NotBlank
        @Size(max = 150)
        @Email
        String email,

        @NotBlank
        @Pattern(
                regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{8,16}$",
                message = "Password must be 8–16 characters and include at least one uppercase letter, lowercase letter, number and special character (@$!%*?&)."
        )
        String password,

        @NotNull
        @Valid
        MobileRequest mobile

) {

        @Override
        public String toString() {
                return "CreateUserRequest[" +
                        "fname=" + fname + "," +
                        "lname=" + lname + "," +
                        "email=" + email + "]";
        }

}