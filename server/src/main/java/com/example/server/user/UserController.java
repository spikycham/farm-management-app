package com.example.server.user;

import java.time.Instant;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.server.user.model.UserRole;
import com.example.server.user.model.dto.RequestCreateUser;
import com.example.server.user.model.dto.ResponseUser;
import com.example.server.utils.RandomId;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/api/user")
public class UserController {
  private final UserService serv;

  public UserController(UserService serv) {
    this.serv = serv;
  }

  @PostMapping
  public ResponseEntity<ResponseUser> postUser(@Valid @RequestBody RequestCreateUser req) {
    return ResponseEntity.created(null).body(serv.createUser(req));
  }

  @GetMapping("/me")
  public ResponseEntity<ResponseUser> getMe() {
    // TODO: get user with the session id in the session table (db_pg).
    var me = new ResponseUser(RandomId.get16(), RandomId.get16(),
        "alex@example.com", "Alex", UserRole.ADMIN,
        Instant.now());
    return ResponseEntity.ok(me);
  }

  // TODO: by organization id
  // TODO: by role?
  // @GetMapping("/list")
  // public ResponseEntity<List<ResponseUser>> getList() {
  // }

  // @PatchMapping
  // public ResponseEntity<ResponseUser> patch() {
  // }

  // @DeleteMapping
  // public ResponseEntity<Void> delete() {
  // }
}
