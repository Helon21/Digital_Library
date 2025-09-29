package com.br.digital_library.ms_user.model.dto;

import jakarta.validation.constraints.Email;

public record UpdateUserRequest(
        String name,
        @Email
        String email,
        String phone,
        String password,
        String confirmPassword
) {
}
