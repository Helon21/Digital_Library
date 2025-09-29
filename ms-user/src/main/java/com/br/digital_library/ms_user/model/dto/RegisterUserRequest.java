package com.br.digital_library.ms_user.model.dto;

import com.br.digital_library.ms_user.model.User;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record RegisterUserRequest(
        @NotBlank(message = "Name cannot be null or empty")
        String name,
        @Email
        @NotBlank(message = "Email cannot be null or empty")
        String email,
        String phone,
        @NotBlank(message = "Password cannot be null or empty")
        String password,
        @NotBlank(message = "Confirm Password cannot be null or empty")
        String confirmPassword
) {
        public static User requestToEntity(RegisterUserRequest request) {
                return new User(
                        null,
                        request.name(),
                        request.email(),
                        request.phone(),
                        request.password(),
                        null
                );
        }
}
