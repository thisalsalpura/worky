package com.thisal.worky.repo;

import com.thisal.worky.entity.Country;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface CountryRepo extends JpaRepository<Country, UUID> {

    Optional<Country> findByCodeAndDial(String code, String dial);

}