package io.github.fatec.spring_auth.controller.response;

public record StatsResponse(
        String userId,
        int level,
        int vitorias,
        int derrotas
) {
}
