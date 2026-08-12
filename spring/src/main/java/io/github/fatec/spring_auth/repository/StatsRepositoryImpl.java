package io.github.fatec.spring_auth.repository;

import io.github.fatec.entity.Stats;
import io.github.fatec.repository.StatsRepository;
import io.github.fatec.spring_auth.repository.adapter.StatsRepositoryImplAdapter;
import io.github.fatec.spring_auth.repository.client.StatsRepositoryWithMongodb;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class StatsRepositoryImpl implements StatsRepository {

    private final StatsRepositoryWithMongodb repository;

    public StatsRepositoryImpl(StatsRepositoryWithMongodb repository) {
        this.repository = repository;
    }

    @Override
    public Optional<Stats> findByUserId(String userId) {
        return repository.findByUserId(userId).map(StatsRepositoryImplAdapter::cast);
    }

    @Override
    public Stats save(Stats stats) {
        return StatsRepositoryImplAdapter.cast(repository.save(StatsRepositoryImplAdapter.cast(stats)));
    }
}
