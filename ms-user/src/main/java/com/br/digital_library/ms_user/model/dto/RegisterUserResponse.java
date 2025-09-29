package com.br.digital_library.ms_user.model.dto;

import com.br.digital_library.ms_user.model.User;

public record RegisterUserResponse(
        Long id,
        String name,
        String email,
        String phone
) {
    public static RegisterUserResponse entityToResponse(User user) {
        return new RegisterUserResponse(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getPhone()
        );
    }
}
