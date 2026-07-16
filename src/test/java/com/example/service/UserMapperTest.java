package com.example.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import java.time.LocalDate;

import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;

import com.example.dto.UserResponse;
import com.example.entity.Contact;
import com.example.entity.User;

class UserMapperTest {

    private final UserMapper mapper = Mappers.getMapper(UserMapper.class);

    @Test
    void shouldMapUserToUserResponseUsingRelatedContact() {
        User user = User.builder()
                .id(1L)
                .username("jane")
                .password("secret")
                .dateOfBirth(LocalDate.of(1990, 1, 15))
                .status("ACTIVE")
                .build();

        Contact contact = Contact.builder()
                .userId(10L)
                .mobileNumber("1234567890")
                .email("jane@example.com")
                .build();

        user.addContact(contact);

        UserResponse response = mapper.mapUserToUserResponse(user);

        assertEquals(1L, response.id());
        assertEquals("jane", response.name());
        assertNull(response.password());
        assertEquals("1990-01-15", response.dob());
        assertEquals("ACTIVE", response.status());
        assertEquals("1234567890", response.mob());
        assertEquals("jane@example.com", response.emailId());
    }
}
