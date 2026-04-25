package io.github.fatec.spring_auth.controller.request;

import io.github.fatec.entity.enumerable.Roles;

public record UserRequest(
        String email,
        String password,
        Roles role
) {
}
