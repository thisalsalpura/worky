package com.thisal.worky.mapper;

import com.thisal.worky.dto.response.AddressResponse;
import com.thisal.worky.entity.Address;
import org.mapstruct.Mapper;

@Mapper(
        config = CentralMapperConfig.class,
        uses = CountryMapper.class
)
public interface AddressMapper {

    AddressResponse toResponse(Address address);

}