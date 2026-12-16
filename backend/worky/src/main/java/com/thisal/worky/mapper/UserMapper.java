//package com.thisal.worky.mapper;
//
//import com.thisal.worky.dto.response.MobileResponse;
//import com.thisal.worky.dto.response.UserResponse;
//import com.thisal.worky.entity.User;
//import org.mapstruct.Mapper;
//import org.mapstruct.Mapping;
//
//@Mapper(
//        componentModel = "spring",
//        uses = AddressMapper.class
//)
//public interface UserMapper {
//
//    @Mapping(
//            target = "mobile",
//            expression = "java(toMobileResponse(user))"
//    )
//    UserResponse toResponse(User user);
//
//    default MobileResponse toMobileResponse(User user) {
//
//        if (user.getMobileCountryCode() == null || user.getMobileNum() == null) {
//            return null;
//        }
//
//        return new MobileResponse(
//                user.getMobileCountryCode(),
//                user.getMobileNum()
//        );
//
//    }
//
//}