package com.example.server.user;

import java.util.Arrays;
import java.util.List;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.server.user.model.User;
import com.example.server.user.model.UserRole;
import com.example.server.user.model.dto.RequestCreateUser;
import com.example.server.user.model.dto.RequestUpdateUser;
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
  public ResponseUser create(RequestCreateUser req) {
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

  public List<ResponseUser> readListByOrganizationId(String oid) {
    return repo.selectAllByOrganizationId(oid);
  }

  public ResponseUser update(RequestUpdateUser req) {
    boolean hasVal = Arrays.stream(req.getClass().getRecordComponents()).anyMatch(component -> {
      try {
        return component.getAccessor().invoke(req) != null;
      } catch(Exception e) {
        throw new RuntimeException(e);
      }
    });
    if (hasVal) {
      var user = new User(req.id(), req.organizationId(), req.email(), req.password(), req.name(), req.role(), null, null);
      repo.updateById(user);
    }
    return repo.selectById(req.id());
  }

  public void delete(String id) {
    repo.deleteById(id);
  }
}
