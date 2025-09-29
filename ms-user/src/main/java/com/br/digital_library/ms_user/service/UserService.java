package com.br.digital_library.ms_user.service;

import com.br.digital_library.ms_user.model.User;
import com.br.digital_library.ms_user.model.dto.RegisterUserRequest;
import com.br.digital_library.ms_user.model.dto.RegisterUserResponse;
import com.br.digital_library.ms_user.model.dto.UpdateUserRequest;
import com.br.digital_library.ms_user.model.dto.UpdateUserResponse;
import com.br.digital_library.ms_user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public RegisterUserResponse createUser(RegisterUserRequest request) {
        User newUser = RegisterUserRequest.requestToEntity(request);
        newUser.setPassword(passwordEncoder.encode(newUser.getPassword()));
        User savedUser = userRepository.save(newUser);
        return RegisterUserResponse.entityToResponse(savedUser);
    }

    public Page<RegisterUserResponse> getAllUsers(Pageable pageable) {
        Page<User> users = userRepository.findAll(pageable);
        return users.map(RegisterUserResponse::entityToResponse);
    }

    public UpdateUserResponse updateUser(UpdateUserRequest request, Long id) {
        User user = userRepository.findById(id).orElseThrow(
                () -> new RuntimeException("User not found")
        );
        if (Objects.nonNull(request.name()))
            user.setName(request.name());

        if (Objects.nonNull(request.email()))
            user.setEmail(request.email());

        if (Objects.nonNull(request.phone()))
            user.setPhone(request.phone());

        if (Objects.nonNull(request.password()) && Objects.nonNull(request.confirmPassword()))
            user.setPassword(passwordEncoder.encode(request.password()));

        userRepository.save(user);

        return UpdateUserResponse.entityToResponse(user);
    }

    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }
}
