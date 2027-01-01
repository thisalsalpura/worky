package com.thisal.worky.dto.response;

public record CountryResponse(
        String code,
        String name,
        String dial,
        String flagCode
) {
}