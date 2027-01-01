package com.thisal.worky.dto.response;

public record MobileResponse(
        CountryResponse mobileCountryCode,
        String mobileNum
) {
}