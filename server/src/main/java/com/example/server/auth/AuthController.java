package com.example.server.auth;

import java.time.Duration;
import java.util.Arrays;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.example.server.auth.model.dto.RequestLogin;
import com.example.server.auth.model.dto.RequestLogout;
import com.example.server.user.model.dto.ResponseUser;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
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
        var user = serv.validateUser(req);
        if (user == null) throw new ResponseStatusException(HttpStatus.UNAUTHORIZED);

        var session = serv.createSession(user.id());

        var cookie = ResponseCookie
                        .from("SESSION_ID")
                        .secure(true) // client carries cookie in https only
                        .httpOnly(true)
                        .sameSite("Lax")
                        .maxAge(Duration.ofDays(1))
                        .value(session.getId())
                        .build();
        var headers = new HttpHeaders();
        headers.set("Set-Cookie", cookie.toString());

        return new ResponseEntity<ResponseUser>(user, headers, HttpStatus.CREATED);
    }

    @PostMapping("/logout")
    public ResponseEntity<Void> logout(@Valid @RequestBody RequestLogout req) {
        serv.deleteSession(req.id());
        return ResponseEntity.noContent().build();
    }

    // TODO: I think this API is not required?
    // Because we can just use /api/user/me to check the login status
    // and validate the session status at filter.
    @GetMapping("/state")
    public ResponseEntity<Boolean> state(HttpServletRequest req) {
        var cookies = req.getCookies();
        if (cookies == null) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED);
        }

        String sessionId = Arrays
            .stream(cookies)
            .filter(cookie -> "SESSION_ID".equals(cookie.getName()))
            .map(Cookie::getValue)
            .findFirst()
            .orElse(null);
        if (sessionId == null) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED);
        }

        return ResponseEntity.ok(serv.readSessionState(sessionId));
    }

    // TODO: reset password when the user not logged in.
}
