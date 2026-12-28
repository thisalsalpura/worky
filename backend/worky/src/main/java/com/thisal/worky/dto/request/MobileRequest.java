package com.thisal.worky.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record MobileRequest(

        @NotBlank
        @Size(max = 10)
        String mobileCountryCode,

        @NotBlank
        @Size(max = 14)
        String mobileNum

) {
}