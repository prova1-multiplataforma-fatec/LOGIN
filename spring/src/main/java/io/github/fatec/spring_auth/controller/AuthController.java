package io.github.fatec.spring_auth.controller;

import io.github.fatec.entity.Token;
import io.github.fatec.entity.User;
import io.github.fatec.repository.UserRepository;
import io.github.fatec.spring_auth.controller.adapter.AuthControllerAdapter;
import io.github.fatec.spring_auth.controller.request.LoginRequest;
import io.github.fatec.spring_auth.controller.response.AuthResponse;
import io.github.fatec.spring_auth.security.TokenSecurity;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AuthController {

    private final TokenSecurity tokenSecurity;
    private final UserRepository userRepository;

    public AuthController(TokenSecurity tokenSecurity, UserRepository userRepository) {
        this.tokenSecurity = tokenSecurity;
        this.userRepository = userRepository;
    }

    @ResponseStatus(HttpStatus.OK)
    @PostMapping("auth")
    public AuthResponse login(@RequestBody LoginRequest request) {
        Token token = tokenSecurity.generateToken(AuthControllerAdapter.cast(request));
        User user = userRepository.findByUsername(request.email());
        return new AuthResponse(user.id(), user.email(), token.value());
    }

    @ResponseStatus(HttpStatus.OK)
    @GetMapping("auth/me")
    public String me(@AuthenticationPrincipal UserDetails userDetails) {
        return userDetails.getUsername();
    }
}
