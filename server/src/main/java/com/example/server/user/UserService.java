package com.example.server.user;

import java.util.Arrays;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.example.server.user.model.User;
import com.example.server.user.model.dto.RequestCreateUser;
import com.example.server.user.model.dto.RequestPatchPassword;
import com.example.server.user.model.dto.RequestUpdateUser;
import com.example.server.user.model.dto.ResponseUser;
import com.example.server.utils.RandomId;

@Service
public class UserService {
    private final UserRepository repo;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository repo, PasswordEncoder passwordEncoder) {
        this.repo = repo;
        this.passwordEncoder = passwordEncoder;
    }

    // PERF: the service layer should only response entities?
    // Or DTO is also okay?
    public ResponseUser create(RequestCreateUser req)  {
        var uid = RandomId.get16();
        var newUser = new User(
            uid,
            req.organizationId(),
            req.email(),
            passwordEncoder.encode(req.password()),
            req.name(),
            req.role(),
            null, null
        );
        var insertedUser = repo.insert(newUser);
        if (insertedUser == null) return null;
        return new ResponseUser(
            insertedUser.getId(),
            insertedUser.getOrganizationId(),
            insertedUser.getEmail(),
            insertedUser.getName(),
            insertedUser.getRole(),
            insertedUser.getCreatedAt()
        );
    }

    public List<ResponseUser> readListByOrganizationId(String oid) {
        return repo.selectAllByOrganizationId(oid); }

    public ResponseUser update(RequestUpdateUser req) {
        boolean hasVal = Arrays.stream(req.getClass().getRecordComponents()).anyMatch(component -> {
            try {
                return component.getAccessor().invoke(req) != null;
            } catch(Exception e) {
                throw new RuntimeException(e);
            }
        });
        if (hasVal) {
            var user = new User(req.id(), req.organizationId(), req.email(), null, req.name(), req.role(), null, null);
            int res = repo.updateById(user);
            if (res == 0) return null;
        }

        var user = repo.selectById(req.id());
        return new ResponseUser(
            user.getId(),
            user.getOrganizationId(),
            user.getEmail(),
            user.getName(),
            user.getRole(),
            user.getCreatedAt()
        );
    }

    public int updatePassword(String uid, RequestPatchPassword req) {
        var user = repo.selectById(uid);
        boolean matches = passwordEncoder.matches(req.currentPassword(), user.getPassword());
        if (!matches) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED);
        }

        var newPasswordHash = passwordEncoder.encode(req.newPassword());
        return repo.updatePasswordById(uid, newPasswordHash);
    }

    public void delete(String id) {
        repo.deleteById(id);
    }
}
