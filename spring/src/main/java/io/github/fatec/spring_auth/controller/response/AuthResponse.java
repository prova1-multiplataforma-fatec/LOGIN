package io.github.fatec.spring_auth.controller.response;

public record AuthResponse(
        String id,
        String username,
        String token
) {
}
