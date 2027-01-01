package com.thisal.worky.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record MobileRequest(

        @NotBlank(message = "Country Code is Required!")
        @Size(max = 2, message = "Country Code must be less than or equal to 2 Characters!")
        String countryCode,

        @NotBlank(message = "Mobile Country Code is Required!")
        @Size(max = 10, message = "Mobile Country Code must be less than or equal to 10 Characters!")
        String mobileCountryCode,

        @NotBlank(message = "Mobile Num is Required!")
        @Size(max = 14, message = "Mobile Num must be less than or equal to 14 Characters!")
        String mobileNum

) {
}