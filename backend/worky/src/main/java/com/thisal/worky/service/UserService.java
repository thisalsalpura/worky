package com.thisal.worky.service;

import com.thisal.worky.dto.request.CreateUserRequest;
import com.thisal.worky.dto.response.UserResponse;
import com.thisal.worky.entity.Country;
import com.thisal.worky.entity.User;
import com.thisal.worky.enums.UserRole;
import com.thisal.worky.enums.UserStatus;
import com.thisal.worky.identity.IdentityProvider;
import com.thisal.worky.mapper.UserMapper;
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

    private final IdentityProvider identityProvider;

    private final UserMapper userMapper;

    @Transactional
    public UserResponse register(CreateUserRequest request) {
        String email = request.email().trim().toLowerCase(Locale.ROOT);
        String countryCode = request.mobile().countryCode().trim();
        String mobileCountryCode = request.mobile().mobileCountryCode().trim();
        String mobileNum = request.mobile().mobileNum().trim();

        if (userRepo.existsByEmail(email)) {
            System.out.println("Email is already Registered!");
            return null;
        }

        Country country = countryRepo.findByCodeAndDial(countryCode, mobileCountryCode)
                .orElseThrow(() -> new IllegalArgumentException("Invalid Country Code or Dial!"));

        if (userRepo.existsByMobileCountryCodeAndMobileNum(country, mobileNum)) {
            System.out.println("Mobile Number is already Registered!");
            return null;
        }

        User user = User.builder()
                .fname(request.fname().trim())
                .lname(request.lname().trim())
                .email(email)
                .mobileCountryCode(country)
                .mobileNum(mobileNum)
                .emailVerified(true)
                .status(UserStatus.ACTIVE)
                .role(UserRole.BUYER)
                .build();

        User saved = userRepo.save(user);
        UserResponse userResponse = userMapper.toResponse(saved);
        identityProvider.register(saved.getEmail(), request.password());

        return userResponse;
    }

}