package com.example.server.auth;

import java.time.Instant;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.server.auth.model.AuthSession;
import com.example.server.auth.model.dto.RequestLogin;
import com.example.server.user.UserRepository;
import com.example.server.user.model.dto.ResponseUser;
import com.example.server.utils.RandomId;

@Service 
public class AuthService {
    private final AuthRepository repo;
    private final UserRepository userRepo;
    private final PasswordEncoder passwordEncoder;

    public AuthService(AuthRepository repo, UserRepository userRepo, PasswordEncoder passwordEncoder) {
        this.repo = repo;
        this.userRepo = userRepo;
        this.passwordEncoder = passwordEncoder;
    }

    // PERF: deactivate the old sessions with `@Transactional`.
    public ResponseUser validateUser(RequestLogin req) {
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

    public AuthSession createSession(String uid) {
        var session = new AuthSession(RandomId.get16(), uid, null, null);
        repo.insert(session);
        return session;
    }

    public void deleteSession(String id) {
        repo.deactivate(id);
    }

    public boolean readSessionState(String id) {
        AuthSession res = repo.selectById(id);
        if (res.getExpiredAt().isBefore(Instant.now())) {
            return true;
        }
        return false;
    }
}
