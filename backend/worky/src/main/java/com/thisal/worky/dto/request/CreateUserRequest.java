package com.thisal.worky.dto.request;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;

public record CreateUserRequest(

        @NotBlank(message = "First Name is Required!")
        @Size(max = 50, message = "First Name must be less than or equal to 50 Characters!")
        String fname,

        @NotBlank(message = "Last Name is Required!")
        @Size(max = 50, message = "Last Name must be less than or equal to 50 Characters!")
        String lname,

        @NotBlank(message = "Email Address is Required!")
        @Size(max = 150, message = "Email Address must be less than or equal to 150 Characters!")
        @Email(message = "Email Address must be a valid Email Address!")
        String email,

        @NotBlank(message = "Password is Required!")
        @Pattern(
                regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{8,16}$",
                message = "Password must be 8–16 characters and include at least one uppercase letter, lowercase letter, number and special character (@$!%*?&)!"
        )
        String password,

        @NotNull(message = "Mobile Number is Required!")
        @Valid
        MobileRequest mobile

) {

        @Override
        public String toString() {
                return "CreateUserRequest" +
                        "[" +
                        " fname=" + fname + "," +
                        " lname=" + lname + "," +
                        " email=" + email + " " +
                        "]";
        }

}