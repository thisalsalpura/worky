package com.thisal.worky.repo;

import com.thisal.worky.entity.Country;
import com.thisal.worky.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface UserRepo extends JpaRepository<User, UUID> {

    boolean existsByEmail(String email);

    boolean existsByMobileCountryCodeAndMobileNum(Country mobileCountryCode, String mobileNum);

}