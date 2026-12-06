package com.example.server.auth;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.server.auth.model.dto.RequestLogin;
import com.example.server.auth.model.dto.RequestLogout;
import com.example.server.user.model.dto.ResponseUser;

import jakarta.validation.Valid;

@RestController 
@RequestMapping("/api/session")
public class AuthController {
    private final AuthService serv;

    public AuthController(AuthService serv) {
        this.serv = serv;
    }

    @PostMapping("/login")
    public ResponseEntity<ResponseUser> login(@Valid @RequestBody RequestLogin req) {
        // TODO: set up the user data to body, and the session data to cookie in the response header.
        return ResponseEntity.created(null).body(serv.createSession(""));
    }

    @PostMapping("/logout")
    public ResponseEntity<Void> logout(@Valid @RequestBody RequestLogout req) {
        serv.deleteSession(req.id());
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/state")
    public ResponseEntity<Boolean> status() {
        // TODO: ask for the session status with the cookie in the request header.
        return ResponseEntity.ok(serv.readSessionState(""));
        
    }
}
