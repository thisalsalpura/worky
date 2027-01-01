package com.thisal.worky.mapper;

import com.thisal.worky.dto.response.MobileResponse;
import com.thisal.worky.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(
        config = CentralMapperConfig.class,
        uses = CountryMapper.class
)
public interface MobileMapper {

    @Mapping(
            target = "mobileCountryCode",
            source = "mobileCountryCode"
    )
    @Mapping(
            target = "mobileNum",
            source = "mobileNum"
    )
    MobileResponse toResponse(User user);

}