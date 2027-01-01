package com.thisal.worky.mapper;

import com.thisal.worky.dto.response.CountryResponse;
import com.thisal.worky.entity.Country;
import org.mapstruct.Mapper;

@Mapper(config = CentralMapperConfig.class)
public interface CountryMapper {

    CountryResponse toResponse(Country country);

}