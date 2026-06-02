package com.example.ticket.repository;

import com.example.ticket.entity.User;
import com.example.ticket.enums.Role;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
Optional<User> findByUsername(String username);

Optional<User> findByRole(Role admin);
}
