package io.github.fatec.spring_auth.controller;

import io.github.fatec.entity.Stats;
import io.github.fatec.repository.StatsRepository;
import io.github.fatec.spring_auth.controller.request.StatsRequest;
import io.github.fatec.spring_auth.controller.response.StatsResponse;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StatsController {

    private static final int DEFAULT_LEVEL = 1;

    private final StatsRepository statsRepository;

    public StatsController(StatsRepository statsRepository) {
        this.statsRepository = statsRepository;
    }

    @ResponseStatus(HttpStatus.OK)
    @GetMapping("stats/{userId}")
    public StatsResponse get(@PathVariable String userId) {
        return toResponse(findOrCreate(userId));
    }

    @ResponseStatus(HttpStatus.OK)
    @PutMapping("stats/{userId}")
    public StatsResponse update(@PathVariable String userId, @RequestBody StatsRequest request) {
        Stats current = findOrCreate(userId);

        Stats updated = new Stats(
                current.id(),
                userId,
                request.level() != null ? request.level() : current.level(),
                request.vitorias() != null ? request.vitorias() : current.vitorias(),
                request.derrotas() != null ? request.derrotas() : current.derrotas());

        return toResponse(statsRepository.save(updated));
    }

    private Stats findOrCreate(String userId) {
        return statsRepository.findByUserId(userId)
                .orElseGet(() -> statsRepository.save(new Stats(null, userId, DEFAULT_LEVEL, 0, 0)));
    }

    private StatsResponse toResponse(Stats stats) {
        return new StatsResponse(stats.userId(), stats.level(), stats.vitorias(), stats.derrotas());
    }
}
