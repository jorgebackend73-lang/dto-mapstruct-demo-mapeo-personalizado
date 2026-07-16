package com.example.service;

import java.util.Optional;
import java.util.Set;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import com.example.dto.UserResponse;
import com.example.entity.Contact;
import com.example.entity.User;

@Mapper(componentModel = "spring")
public interface UserMapper {

    @Mapping(source = "id", target = "id")
    @Mapping(source = "username", target = "name")
    @Mapping(target = "password", ignore = true)
    @Mapping(source = "dateOfBirth", target = "dob")
    @Mapping(source = "status", target = "status", defaultValue = "INACTIVE")
    @Mapping(target = "mob", source = "contacts", qualifiedByName = "firstContactMobile")
    @Mapping(target = "emailId", source = "contacts", qualifiedByName = "firstContactEmail")
    UserResponse mapUserToUserResponse(User user);

    @Named("firstContactMobile")
    static String mapFirstContactMobile(Set<Contact> contacts) {
        return Optional.ofNullable(contacts)
                .flatMap(c -> c.stream().findFirst())
                .map(Contact::getMobileNumber)
                .orElse(null);
    }

    @Named("firstContactEmail")
    static String mapFirstContactEmail(Set<Contact> contacts) {
        return Optional.ofNullable(contacts)
                .flatMap(c -> c.stream().findFirst())
                .map(Contact::getEmail)
                .orElse(null);
    }

    @Named("maskPhone")
    static String getPhoneNumber(String phone) {
        if (phone == null || phone.isBlank()) {
            return null;
        }
        return phone.replaceAll("\\d(?=\\d{3})", "*");
    }
}
