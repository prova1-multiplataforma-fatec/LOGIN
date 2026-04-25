package io.github.fatec.spring_auth.repository.client;

import io.github.fatec.spring_auth.repository.orm.UserOrm;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepositoryWithMongodb extends MongoRepository<UserOrm, String> {

    Optional<UserOrm> findByUsername(String username);
}
