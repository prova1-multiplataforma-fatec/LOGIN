package io.github.fatec.spring_auth.controller.request;

public record LoginRequest(
        String email,
        String password
) {
}
