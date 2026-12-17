package com.thisal.worky.mapper;

import com.thisal.worky.dto.response.UserResponse;
import com.thisal.worky.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(
        config = CentralMapperConfig.class,
        uses = {
                MobileMapper.class,
                AddressMapper.class
        }
)
public interface UserMapper {

    @Mapping(
            target = "mobile",
            source = "."
    )
    UserResponse toResponse(User user);

}