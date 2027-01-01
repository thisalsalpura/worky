package com.thisal.worky.dto.response;

public record AddressResponse(
        String addressLine1,
        String addressLine2,
        String city,
        String postalCode,
        CountryResponse country
) {
}