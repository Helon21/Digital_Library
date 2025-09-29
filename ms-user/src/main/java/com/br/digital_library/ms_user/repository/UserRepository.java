package com.br.digital_library.ms_user.repository;

import com.br.digital_library.ms_user.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}
