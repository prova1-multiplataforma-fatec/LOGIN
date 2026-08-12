package io.github.fatec.spring_auth.repository.client;

import io.github.fatec.spring_auth.repository.orm.StatsOrm;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface StatsRepositoryWithMongodb extends MongoRepository<StatsOrm, String> {

    Optional<StatsOrm> findByUserId(String userId);
}
