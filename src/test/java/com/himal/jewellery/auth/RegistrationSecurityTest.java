package com.himal.jewellery.auth;

import com.himal.jewellery.user.RegisterRequestDto;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;

import static org.junit.jupiter.api.Assertions.assertFalse;

class RegistrationSecurityTest {

    @Test
    void publicRegistrationDtoDoesNotExposeRole() {
        for (Field field : RegisterRequestDto.class.getDeclaredFields()) {
            assertFalse(field.getName().equalsIgnoreCase("role"));
        }
    }
}
