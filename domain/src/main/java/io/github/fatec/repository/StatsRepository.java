package io.github.fatec.repository;

import io.github.fatec.entity.Stats;

import java.util.Optional;

public interface StatsRepository {
    Optional<Stats> findByUserId(String userId);

    Stats save(Stats stats);
}
