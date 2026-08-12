package io.github.fatec.entity;

public record Stats(
        String id,
        String userId,
        int level,
        int vitorias,
        int derrotas
) {
}
