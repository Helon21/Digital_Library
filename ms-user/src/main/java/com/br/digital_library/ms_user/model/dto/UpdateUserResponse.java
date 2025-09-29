package com.br.digital_library.ms_user.model.dto;

import com.br.digital_library.ms_user.model.User;

public record UpdateUserResponse(

        String name,
        String email,
        String phone
) {
    public static UpdateUserResponse entityToResponse(User user) {
        return new UpdateUserResponse(
                user.getName(),
                user.getEmail(),
                user.getPhone()
        );
    }
}
