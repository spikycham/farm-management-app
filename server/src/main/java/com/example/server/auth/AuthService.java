package com.example.server.auth;


import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.server.auth.model.dto.RequestAuthLogin;
import com.example.server.user.UserRepository;
import com.example.server.user.model.dto.ResponseUser;

@Service 
public class AuthService {
    private final UserRepository userRepo;
    private final PasswordEncoder passwordEncoder;

    public AuthService(UserRepository userRepo, PasswordEncoder passwordEncoder) {
        this.userRepo = userRepo;
        this.passwordEncoder = passwordEncoder;
    }

    public ResponseUser validateUser(RequestAuthLogin req) {
        var user = userRepo.selectByEmail(req.email());
        if (user == null) return null;

        boolean matches = passwordEncoder.matches(req.password(), user.getPassword());
        if (!matches) return null;

        return new ResponseUser(
            user.getId(),
            user.getOrganizationId(),
            user.getEmail(),
            user.getName(),
            user.getRole(),
            user.getCreatedAt());
    }
}
