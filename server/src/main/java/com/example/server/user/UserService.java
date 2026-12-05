package com.example.server.user;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.server.user.model.User;
import com.example.server.user.model.UserRole;
import com.example.server.user.model.dto.RequestCreateUser;
import com.example.server.user.model.dto.ResponseUser;
import com.example.server.utils.RandomId;

@Service
public class UserService {
  private final UserRepository repo;
  private final PasswordEncoder pe;

  public UserService(UserRepository repo, PasswordEncoder pe) {
    this.repo = repo;
    this.pe = pe;
  }

  // TODO: the role handler
  public ResponseUser createUser(RequestCreateUser req) {
    var uid = RandomId.get16();
    var newUser = new User(
        uid,
        req.organizationId(),
        req.email(),
        pe.encode(req.password()),
        req.name(),
        req.role(),
        null, null);
    repo.insert(newUser);

    return repo.selectById(uid);
  }
}
