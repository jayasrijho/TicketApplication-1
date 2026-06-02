package com.example.ticket.service;

import com.example.ticket.dto.*;
import com.example.ticket.entity.User;
import com.example.ticket.enums.Role;
import com.example.ticket.repository.UserRepository;
import com.example.ticket.security.JwtUtil;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

private final UserRepository repo;
private final PasswordEncoder encoder;
private final JwtUtil jwtUtil;

public AuthService(UserRepository repo, PasswordEncoder encoder, JwtUtil jwtUtil) {
this.repo = repo;
this.encoder = encoder;
this.jwtUtil = jwtUtil;
}

public void register(RegisterRequestDTO dto) {
User user = new User();
user.setUsername(dto.getUsername());
user.setEmail(dto.getEmail());
user.setPassword(encoder.encode(dto.getPassword()));
// Role decision logic
if (dto.getRole() != null) {
    user.setRole(dto.getRole());
} else {
    user.setRole(Role.USER); 
}
repo.save(user);
}

public String login(LoginRequestDTO dto) {

    User user = repo.findByUsername(dto.getUsername())
            .orElseThrow(() -> new RuntimeException("User not found"));

    if (!encoder.matches(dto.getPassword(), user.getPassword())) {
        throw new RuntimeException("Invalid password");
    }

    return jwtUtil.generateToken(
            user.getUsername(),
            user.getRole() );
}
}

   

   
        
     

       

