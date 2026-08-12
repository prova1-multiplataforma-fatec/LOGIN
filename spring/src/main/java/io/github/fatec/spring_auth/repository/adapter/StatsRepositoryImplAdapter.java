package io.github.fatec.spring_auth.repository.adapter;

import io.github.fatec.entity.Stats;
import io.github.fatec.spring_auth.repository.orm.StatsOrm;

public final class StatsRepositoryImplAdapter {

    private StatsRepositoryImplAdapter() {
    }

    public static StatsOrm cast(Stats stats) {
        return new StatsOrm(
                stats.id(),
                stats.userId(),
                stats.level(),
                stats.vitorias(),
                stats.derrotas());
    }

    public static Stats cast(StatsOrm orm) {
        return new Stats(
                orm.id(),
                orm.userId(),
                orm.level(),
                orm.vitorias(),
                orm.derrotas());
    }
}
