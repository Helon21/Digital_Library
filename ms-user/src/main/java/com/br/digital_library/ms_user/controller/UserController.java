package com.br.digital_library.ms_user.controller;

import com.br.digital_library.ms_user.model.dto.RegisterUserRequest;
import com.br.digital_library.ms_user.model.dto.RegisterUserResponse;
import com.br.digital_library.ms_user.model.dto.UpdateUserRequest;
import com.br.digital_library.ms_user.model.dto.UpdateUserResponse;
import com.br.digital_library.ms_user.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping("/create")
    public ResponseEntity<RegisterUserResponse> createUser(@RequestBody RegisterUserRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(userService.createUser(request));
    }

    @GetMapping
    public ResponseEntity<Page<RegisterUserResponse>> getAllUsers(
            @PageableDefault(size = 10) Pageable pageable
    ) {
        return ResponseEntity.ok(userService.getAllUsers(pageable));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<UpdateUserResponse> updateUser(@RequestBody UpdateUserRequest request, @PathVariable Long id) {
        return ResponseEntity.ok(userService.updateUser(request, id));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return ResponseEntity.noContent().build();
    }
}
