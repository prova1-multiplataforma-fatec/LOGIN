package io.github.fatec.spring_auth.controller.request;

public record StatsRequest(
        Integer level,
        Integer vitorias,
        Integer derrotas
) {
}
