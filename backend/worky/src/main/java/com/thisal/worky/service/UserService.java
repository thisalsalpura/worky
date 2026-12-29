package com.thisal.worky.service;

import com.thisal.worky.dto.request.CreateUserRequest;
import com.thisal.worky.dto.response.UserResponse;
import com.thisal.worky.repo.CountryRepo;
import com.thisal.worky.repo.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Locale;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepo userRepo;

    private final CountryRepo countryRepo;

    @Transactional
    public UserResponse register(CreateUserRequest request) {
        String email = request.email().trim().toLowerCase(Locale.ROOT);
        String countryCode = request.mobile().countryCode().trim();
        String mobileCountryCode = request.mobile().mobileCountryCode().trim();
        String mobileNum = request.mobile().mobileNum().trim();


        return null;
    }

}