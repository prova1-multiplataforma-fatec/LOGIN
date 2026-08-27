package io.github.fatec.entity;

import io.github.fatec.entity.enumerable.Roles;

public record User(
    String id,
    String email,
    String password,
    Roles[] roles
) {
    
}
