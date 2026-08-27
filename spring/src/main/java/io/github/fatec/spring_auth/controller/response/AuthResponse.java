package io.github.fatec.spring_auth.controller.response;

import io.github.fatec.entity.enumerable.Roles;

public record AuthResponse(
                String id,
                String username,
                Roles[] roles) {
}
