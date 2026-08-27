package io.github.fatec.spring_auth.controller;

import io.github.fatec.entity.Token;
import io.github.fatec.entity.User;
import io.github.fatec.repository.UserRepository;
import io.github.fatec.spring_auth.controller.adapter.AuthControllerAdapter;
import io.github.fatec.spring_auth.controller.request.LoginRequest;
import io.github.fatec.spring_auth.controller.response.AuthResponse;
import io.github.fatec.spring_auth.security.TokenSecurity;
import io.github.fatec.spring_auth.security.dto.AuthUserDetails;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseCookie;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AuthController {

    public static final String COOKIE_NAME = "access_token";

    private final TokenSecurity tokenSecurity;
    private final UserRepository userRepository;

    @Value("${security.jwt.expiration-ms}")
    private long expirationMs;

    @Value("${security.jwt.cookie-secure:true}")
    private boolean cookieSecure;

    public AuthController(TokenSecurity tokenSecurity, UserRepository userRepository) {
        this.tokenSecurity = tokenSecurity;
        this.userRepository = userRepository;
    }

    @ResponseStatus(HttpStatus.OK)
    @PostMapping("auth")
    public AuthResponse login(@RequestBody LoginRequest request, HttpServletResponse response) {
        Token token = tokenSecurity.generateToken(AuthControllerAdapter.cast(request));
        User user = userRepository.findByUsername(request.email());
        response.addHeader(HttpHeaders.SET_COOKIE, buildCookie(token.value(), expirationMs / 1000).toString());
        return new AuthResponse(user.id(), user.email(), user.roles());
    }

    @ResponseStatus(HttpStatus.OK)
    @PostMapping("auth/logout")
    public void logout(HttpServletResponse response) {
        response.addHeader(HttpHeaders.SET_COOKIE, buildCookie("", 0).toString());
    }

    @ResponseStatus(HttpStatus.OK)
    @GetMapping("auth/me")
    public AuthResponse me(@AuthenticationPrincipal AuthUserDetails userDetails) {
        User user = userDetails.user();
        return new AuthResponse(user.id(), user.email(), user.roles());
    }

    private ResponseCookie buildCookie(String value, long maxAgeSeconds) {
        return ResponseCookie.from(COOKIE_NAME, value)
                .httpOnly(true)
                .secure(cookieSecure)
                .sameSite("Lax")
                .path("/")
                .maxAge(maxAgeSeconds)
                .build();
    }
}
