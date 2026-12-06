package com.example.server.auth;

import java.time.Instant;

import org.springframework.stereotype.Service;

import com.example.server.auth.model.AuthSession;
import com.example.server.user.UserRepository;
import com.example.server.user.model.dto.ResponseUser;
import com.example.server.utils.RandomId;

@Service 
public class AuthService {
    private final AuthRepository repo;
    private final UserRepository userRepo;

    public AuthService(AuthRepository repo, UserRepository userRepo) {
        this.repo = repo;
        this.userRepo = userRepo;
    }

    // PERF: deactivate the old sessions with `@Transactional`.
    public ResponseUser createSession(String userId) {
        repo.insert(new AuthSession(RandomId.get16(), userId));
        return userRepo.selectById(userId);
    }

    public void deleteSession(String id) {
        repo.deactivate(id);
    }

    public boolean readSessionState(String id) {
        var res = repo.selectById(id);
        if (res.getExpiredAt().isBefore(Instant.now())) {
            return true;
        }
        return false;
    }
}
