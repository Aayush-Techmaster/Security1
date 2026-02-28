package com.security1.Security1;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepo extends JpaRepository<UserEntity,Long> {

    Optional<UserEntity> findByUsernameAndIsActive(String username,Boolean isActive);
}
