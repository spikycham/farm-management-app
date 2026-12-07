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
import org.springframework.web.bind.annotation.RequestParam;

import com.example.server.user.model.UserRole;
import com.example.server.user.model.dto.RequestCreateUser;
import com.example.server.user.model.dto.RequestDeleteUser;
import com.example.server.user.model.dto.RequestUpdateUser;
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
        var resp = serv.create(req);
        if (resp == null) return ResponseEntity.status(409).build();
        return ResponseEntity.created(null).body(resp);
    }

    @GetMapping("/me")
    public ResponseEntity<ResponseUser> getMe() {
        // TODO: get user with the session id in the session table (db_pg).
        var me = new ResponseUser(
          RandomId.get16(),
          RandomId.get16(),
          "alex@example.com",
          "Alex", UserRole.ADMIN,
          Instant.now());
        return ResponseEntity.ok(me);
    }

    // TODO: by role?
    @GetMapping("/list")
    public ResponseEntity<List<ResponseUser>> getList(@RequestParam(required = true, name = "oid") String oid) {
        if (oid.length() != 16) return ResponseEntity.badRequest().build();

        return ResponseEntity.ok(serv.readListByOrganizationId(oid));
    }

    @PatchMapping
    public ResponseEntity<ResponseUser> patch(@Valid @RequestBody RequestUpdateUser req) {
        var resp = serv.update(req);
        if (resp == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(resp);
    }

    @DeleteMapping
    public ResponseEntity<Void> delete(@Valid @RequestBody RequestDeleteUser req) {
        serv.delete(req.id());
        return ResponseEntity.noContent().build();
    }
}
